package com.example.demo.controller;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.EncryptedRequestDto;
import com.example.demo.dto.SignatureResponseDto;
import com.example.demo.service.EnsService;

@RestController
@RequestMapping("/api")
public class EnsController {
	
	private final EnsService ensService;
	
	public EnsController(EnsService ensService) {
		this.ensService = ensService;
	}
	
	@PostMapping("/signature")
	public ResponseEntity<SignatureResponseDto> createSignature(
			@Valid @RequestBody EncryptedRequestDto request){
		
		
		//TODO:ペイロードの復号
//		復号データからEnsRequestDtoに変換
//		アドレスの取得
//		-アドレスに署名
//		-結果の返却
		// Serviceのメソッドを呼び出し、処理を委譲する
		SignatureResponseDto result = ensService.processSignatureRequest(request.getPayload());
		// Serviceからの結果をクライアントに返す
		return ResponseEntity.ok(result);
	}
}
