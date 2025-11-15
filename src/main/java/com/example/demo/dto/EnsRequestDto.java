package com.example.demo.dto;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class EnsRequestDto {
	@NotBlank(message = "addressは必須です.")
	private String str;
	
	@NotBlank(message = "チャレンジは必須です.")
	private String challenge;
	
	@NotBlank(message = "送信元アドレスは必須です.")
	private String senderAddress;
}
