package com.practice.auditor;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AuditorApplication {

	public static void main(String[] args) {
		SpringApplication.run(AuditorApplication.class, args);
	}

}
