package com.example.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.web3j.protocol.Web3j;
import org.web3j.protocol.http.HttpService;

@Configuration
public class BlockchainConfig {
	@Value("${infura.url}")
	private String infuraUrl;
	
	@Bean
	public Web3j web3j() {
		Web3j web3j = Web3j.build(new HttpService(infuraUrl));
		return web3j;
	}
}
