package com.example.Tp_soap;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = "com.example")
public class TpSoapApplication {

	public static void main(String[] args) {
		SpringApplication.run(TpSoapApplication.class, args);
	}

}
