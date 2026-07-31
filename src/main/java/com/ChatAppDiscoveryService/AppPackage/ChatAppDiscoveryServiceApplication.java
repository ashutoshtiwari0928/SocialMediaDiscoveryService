package com.ChatAppDiscoveryService.AppPackage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.netflix.eureka.server.EnableEurekaServer;

@SpringBootApplication
@EnableEurekaServer
public class ChatAppDiscoveryServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ChatAppDiscoveryServiceApplication.class, args);
	}

}
