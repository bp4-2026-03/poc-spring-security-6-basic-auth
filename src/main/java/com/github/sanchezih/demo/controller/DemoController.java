package com.github.sanchezih.demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class DemoController {

	@GetMapping("/public")
	public String getPublicEndpoint() {
		return "Hola desde endpoint publico";
	}

	@GetMapping("/user")
	public String getUserEndpoint() {
		return "Hola desde endpoint user";
	}

	@GetMapping("/admin")
	public String getAdminEndpoint() {
		return "Hola desde endpoint admin";
	}

}