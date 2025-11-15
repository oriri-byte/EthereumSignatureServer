package com.example.demo.service;

import org.springframework.stereotype.Service;

import com.example.demo.dto.EnsRequestDto;
import com.example.demo.dto.SignatureResponseDto;
import com.example.demo.service.blockchain.BlockchainService;
import com.example.demo.service.decryption.DecryptionService;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EnsService {
	private final DecryptionService decryptionService;
    private final BlockchainService blockchainService;
    private final ObjectMapper objectMapper;
    
    public EnsService(
    		DecryptionService decryptionService, 
            BlockchainService blockchainService, 
            ObjectMapper objectMapper) {
		this.decryptionService = decryptionService;
		this.blockchainService = blockchainService;
		this.objectMapper = objectMapper;
	}
    
    public SignatureResponseDto processSignatureRequest(String encryptedPayload) {
        try {
            String decryptedJson = decryptionService.decrypt(encryptedPayload);
            EnsRequestDto ensRequest = objectMapper.readValue(decryptedJson, EnsRequestDto.class);
            return blockchainService.createResponse(ensRequest);
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("リクエストの処理に失敗しました", e);
        }
    }
}
