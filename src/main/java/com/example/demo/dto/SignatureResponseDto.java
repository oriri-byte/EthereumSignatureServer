package com.example.demo.dto;

import java.math.BigInteger;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SignatureResponseDto {

    private String address;
    private BigInteger nonce;
    private BigInteger gasPrice;
    private String signature;
}