package com.rdkp63.ecom_notification_services;

import org.springframework.boot.SpringApplication;

public class TestEcomNotificationServicesApplication {

	public static void main(String[] args) {
		SpringApplication.from(EcomNotificationServicesApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
