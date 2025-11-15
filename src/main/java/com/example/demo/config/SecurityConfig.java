package com.example.demo.config;

import java.security.Security;

import org.bouncycastle.jce.provider.BouncyCastleProvider;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SecurityConfig {
	static {
		if (Security.getProvider(BouncyCastleProvider.PROVIDER_NAME) == null) {
			System.out.println("Bouncy Castle プロバイダを登録します。");
			Security.addProvider(new BouncyCastleProvider());
		}
	}
}
