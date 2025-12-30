package com.example.filter_interceptor_demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/testing")
public class AuthenticationController {
	
	private static Logger log=LoggerFactory.getLogger(AuthenticationController.class);
	@GetMapping("/test")
	public void test()
	{
		log.info("Inside test method");
	}

}
