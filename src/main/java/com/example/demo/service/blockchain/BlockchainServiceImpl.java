package com.example.demo.service.blockchain;

import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.SignatureException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.crypto.Sign;
import org.web3j.ens.EnsResolver;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.core.DefaultBlockParameterName;
import org.web3j.utils.Numeric;

import com.example.demo.dto.EnsRequestDto;
import com.example.demo.dto.SignatureResponseDto;

@Service
public class BlockchainServiceImpl implements BlockchainService {

    private final Web3j web3j;
    private final Credentials credentialsForResponse; // 署名用の認証情報
    private final AddressBookService addressBookService;

    public BlockchainServiceImpl(
            Web3j web3j,
            @Value("${sign.privateKey}") String privateKey,
            AddressBookService addressBookService) {
        this.web3j = web3j;
        this.credentialsForResponse = Credentials.create(privateKey);
        this.addressBookService = addressBookService;
    }

    @Override
    public SignatureResponseDto createResponse(EnsRequestDto request) {
        System.out.println("--- BlockchainService Start ---");
        
        try {
            // --- ENS名からアドレスを解決 ---
        	String addressName = request.getStr();
//        	String resolvedAddress = addressBookService.resolveAddress(addressName);
//        	String resolvedAddress="0x7Ea107d18E4865EcE17a482654e0339EFbe4b0CC";
        	EnsResolver ensResolver = new EnsResolver(web3j);
        	
        	long startTime = System.currentTimeMillis(); // 計測開始時刻 (ミリ秒)

            String resolvedAddress = ensResolver.resolve(addressName);
            
            long endTime = System.currentTimeMillis();   // 計測終了時刻 (ミリ秒)
            long duration = endTime - startTime;         // かかった時間
            System.out.println("ENS解決にかかった時間: " + duration + " ms");
        	
            System.out.println("解決されたアドレス: " + resolvedAddress);

            // --- 署名対象のメッセージを作成 ---
            
            BigInteger nonce = web3j.ethGetTransactionCount(request.getSenderAddress(), DefaultBlockParameterName.LATEST)
            		.send()
            		.getTransactionCount();
            BigInteger gasPrice = web3j.ethGasPrice().send().getGasPrice();
            
         // --- 生成した署名の検証(仮) ---
            String messageToSign = resolvedAddress + nonce + gasPrice + request.getChallenge();
//            System.out.println("SERVER SIGNING MESSAGE: [" + messageToSign + "]");
            String signature = generateSignature(messageToSign);
//          boolean isVerified = verifySignature(signature, messageToSign);
//          System.out.println("署名は有効ですか？ -> " + isVerified);
            
//            verifySignature(messageToSign, signature);
            
            return new SignatureResponseDto(resolvedAddress, nonce, gasPrice, signature);

        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("ENS名の解決または署名生成に失敗しました。", e);
        }
    }
    
    private String generateSignature(String messageToSign) {
    	System.out.println("署名対象メッセージ: \n" + messageToSign);
        byte[] messageBytes = messageToSign.getBytes(StandardCharsets.UTF_8);

        // --- メッセージに署名 ---
        Sign.SignatureData signatureData = Sign.signMessage(messageBytes, this.credentialsForResponse.getEcKeyPair());
        System.out.println("署名を生成しました。");

        // --- 署名データを16進数文字列に変換して結合 ---
        String signature = Numeric.toHexString(signatureData.getR()) +
                           Numeric.toHexString(signatureData.getS()).substring(2) +
                           Numeric.toHexString(signatureData.getV()).substring(2);
        
        return signature;
    }
    
    private void verifySignature(String message, String sigHex) {
    	String originalPubKey = "b4fb39d0d6916e0482d962487e7e849ec5fa066f223fac91c171842d67050dc288d09513a7227874e92cff126346dcde137bbac47a26539e65644ccaff78fe62";

    	System.out.println("--- 署名検証開始 ---");
        byte[] messageBytes = message.getBytes(StandardCharsets.UTF_8);

        // 1. 16進数文字列の署名を r, s, v に分解する
        // r = 32バイト = 64文字 (+ "0x"で66文字)
        // s = 32バイト = 64文字
        // v = 1バイト = 2文字
        byte[] r = Numeric.hexStringToByteArray(sigHex.substring(0, 66));
        byte[] s = Numeric.hexStringToByteArray("0x" + sigHex.substring(66, 130));
        byte v = Numeric.hexStringToByteArray("0x" + sigHex.substring(130, 132))[0];
        
        Sign.SignatureData signatureData = new Sign.SignatureData(v, r, s);

        // 署名とメッセージから公開鍵を復元する
        BigInteger recoveredPubKey;
		try {
			recoveredPubKey = Sign.signedMessageToKey(messageBytes, signatureData);
			System.out.println("事前に生成した公開鍵:\t" + originalPubKey);
			System.out.println("復元された公開鍵:\t\t" + recoveredPubKey.toString(16));
//			return (new BigInteger(originalPubKey)).equals(recoveredPubKey);
			System.out.println("比較結果: " + (new BigInteger(originalPubKey, 16)).equals(recoveredPubKey));
			System.out.println("---署名検証終了---");		
		} catch (SignatureException e) {
			System.out.println("公開鍵の復元に失敗しました。");
			e.printStackTrace();
		}
       
    }
}

