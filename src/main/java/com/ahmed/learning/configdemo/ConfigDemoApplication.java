package com.ahmed.learning.configdemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationPropertiesScan;

@SpringBootApplication
@ConfigurationPropertiesScan("com.ahmed.learning.configdemo.config")
public class ConfigDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(ConfigDemoApplication.class, args);
	}

}
