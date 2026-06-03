package com.ahmed.learning.configdemo;

import com.ahmed.learning.configdemo.config.AppProperties;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigController {
	private final AppProperties appProperties;

	public ConfigController(AppProperties appProperties) {
		this.appProperties = appProperties;
	}

	@GetMapping("/config")
	public AppProperties getConfig() {
		return appProperties;
	}
}
