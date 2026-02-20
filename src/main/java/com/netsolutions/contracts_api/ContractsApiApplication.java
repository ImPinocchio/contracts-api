package com.netsolutions.contracts_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class ContractsApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(ContractsApiApplication.class, args);
	}

}
