package com.qrauth.qr_auth_server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class })
public class QrAuthServerApplication {

	public static void main(String[] args) {
		SpringApplication.run(QrAuthServerApplication.class, args);
	}

}
