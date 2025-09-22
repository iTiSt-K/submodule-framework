package com.yeppplus.example.common_framework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
// @ComponentScan(basePackages = "com.yeppplus.example")
public class CommonFrameworkApplication {

	public static void main(String[] args) {
		SpringApplication.run(CommonFrameworkApplication.class, args);
	}

}
