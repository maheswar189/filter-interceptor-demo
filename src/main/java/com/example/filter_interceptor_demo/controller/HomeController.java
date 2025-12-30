package com.example.filter_interceptor_demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.filter_interceptor_demo.controller.interceptor.LoggingInterceptor;
import com.example.filter_interceptor_demo.dto.HomeDto;


@RestController
@RequestMapping("/v1/home/")
public class HomeController {
	
	 private static final Logger log =
	            LoggerFactory.getLogger(LoggingInterceptor.class);
	@GetMapping("/visitHome")
	public ResponseEntity<HomeDto> visitHome(@RequestBody HomeDto homeDto)
	{
		log.info("Inside Home controller and visit home::"+homeDto);
		homeDto.setCity("HYD");
		return new ResponseEntity<HomeDto>(homeDto, HttpStatus.OK);
	}
	
	@PostMapping("/addLuggae")
	public ResponseEntity<String> addLuggage()
	{
		log.info("Inside of add luggage method::");
		return new ResponseEntity<String>("Luggage is added...", HttpStatus.OK);
	}

}
