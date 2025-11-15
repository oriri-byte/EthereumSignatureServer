package com.example.demo.service.blockchain;

import com.example.demo.dto.EnsRequestDto;
import com.example.demo.dto.SignatureResponseDto;

public interface BlockchainService {
	SignatureResponseDto createResponse(EnsRequestDto request);
}
