package com.example.demo.service.decryption;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.stream.Collectors;

import javax.crypto.Cipher;

import org.springframework.stereotype.Service;

@Service
public class DecryptionServiceImpl implements DecryptionService {

    private final PrivateKey privateKey;

    public DecryptionServiceImpl() {
        try {
            this.privateKey = loadPrivateKey();
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("秘密鍵の読み込みに失敗しました。", e);
        }
    }

    @Override
    public String decrypt(String encryptedPayload) {
        System.out.println("--- DecryptionService start ---");
        System.out.println("受け取った暗号化ペイロード: " + encryptedPayload);

        try {
            byte[] encryptedBytes = Base64.getDecoder().decode(encryptedPayload);
            //暗号化アルゴリズム選択(RSA or ECIES)
//            Cipher cipher = Cipher.getInstance("RSA/ECB/PKCS1Padding");
            Cipher cipher = Cipher.getInstance("ECIES", "BC");

            cipher.init(Cipher.DECRYPT_MODE, this.privateKey);
            byte[] decryptedBytes = cipher.doFinal(encryptedBytes);
            String decryptedJson = new String(decryptedBytes, "UTF-8");
            System.out.println("復号後のJSON: " + decryptedJson);
            System.out.println("---DecryptionService End ---");
            return decryptedJson;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("ペイロードの復号に失敗しました。", e);
        }
    }

    /**
     * src/main/resources/keys/private_key.pem ファイルから秘密鍵を読み込む
     */
    private PrivateKey loadPrivateKey() throws Exception {
    	//暗号化アルゴリズム選択(RSA or ECIES)
//        InputStream inputStream = getClass().getClassLoader().getResourceAsStream("keys/private_key.pem");
    	InputStream inputStream = getClass().getClassLoader().getResourceAsStream("keys/curve_private_key_pkcs8.pem");
        if (inputStream == null) {
            throw new RuntimeException("秘密鍵ファイルが見つかりません: keys/private_key.pem");
        }
        
        try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
            String pemContent = reader.lines().collect(Collectors.joining("\n"));

            // PEMファイルのヘッダーとフッターを削除し、Base64部分のみを抽出
            String privateKeyPEM = pemContent
                    .replace("-----BEGIN PRIVATE KEY-----", "")
                    .replace("-----END PRIVATE KEY-----", "")
                    .replaceAll("\\s", ""); // すべての空白文字（改行、スペース、タブ等）を削除
                    

            byte[] decodedKey = Base64.getDecoder().decode(privateKeyPEM);

            PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decodedKey);
            
            //暗号化アルゴリズム選択(RSA or ECIES)
//            KeyFactory keyFactory = KeyFactory.getInstance("RSA");
            KeyFactory keyFactory = KeyFactory.getInstance("EC", "BC");
            
            return keyFactory.generatePrivate(keySpec);
        }
    }
}