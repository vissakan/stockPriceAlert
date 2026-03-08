package com.justin.project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class StockAlertProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockAlertProjectApplication.class, args);
	}

}
