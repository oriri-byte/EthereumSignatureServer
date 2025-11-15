package com.example.demo.service.blockchain;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.web3j.crypto.Credentials;
import org.web3j.protocol.Web3j;
import org.web3j.tx.gas.DefaultGasProvider;

import com.example.demo.service.blockchain.smartContract.AddressBook;

@Service
public class AddressBookService {
	private final Web3j web3j;
	private final Credentials credentials;
	private final AddressBook addressBookContract;
	
	public AddressBookService(Web3j web3j,
			@Value("${eth.smartContract.privateKey}") String privateKey,
			@Value("${eth.smartContract.address}") String contractAddress) {
		this.web3j = web3j;
		this.credentials = Credentials.create(privateKey);
		this.addressBookContract = AddressBook.load(
				contractAddress, 
				web3j, 
				credentials, 
				new DefaultGasProvider() // ガスプロバイダーを適切に設定
		);
	}
	
	public String resolveAddress(String name) {
		String resolvedAddress;
		try {
			resolvedAddress = addressBookContract.resolve(name).send();
		} catch (Exception e) {
			e.printStackTrace();
			throw new RuntimeException("アドレスの解決に失敗しました: " + name, e);
		}
//		final String ZERO_ADDRESS = "0x0000000000000000000000000000000000000000"; 
		
//		if (resolvedAddress == null || resolvedAddress.equalsIgnoreCase(ZERO_ADDRESS)) {
//			throw new RuntimeException("アドレスが見つかりませんでした (未登録): " + name);
//		}
		return resolvedAddress;
	}
	
}
