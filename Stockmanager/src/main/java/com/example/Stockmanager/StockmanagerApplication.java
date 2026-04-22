package com.example.Stockmanager;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

@EnableKafka
@SpringBootApplication
public class StockmanagerApplication {

	public static void main(String[] args) {
		SpringApplication.run(StockmanagerApplication.class, args);
	}

}
