package com.example.filter_interceptor_demo.interceptor.config;

import java.util.List;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import com.example.filter_interceptor_demo.controller.interceptor.AuthenticationInterceptor;
import com.example.filter_interceptor_demo.controller.interceptor.LoggingInterceptor;

@Configuration
public class InterceptorConfig implements WebMvcConfigurer {

	@Qualifier
	private final LoggingInterceptor loggingInterceptor;
	
	
	private final AuthenticationInterceptor authenticationInteceptor;

	public InterceptorConfig(LoggingInterceptor loggingInterceptor,AuthenticationInterceptor authenticationInteceptor) {
		this.loggingInterceptor = loggingInterceptor;
		this.authenticationInteceptor=authenticationInteceptor;
	}

	public void addInterceptors(InterceptorRegistry registry) {
		System.out.println("Inside of add Interceptorss");
		registry.addInterceptor(loggingInterceptor).addPathPatterns(List.of("/v1/home/**"));
		registry.addInterceptor(authenticationInteceptor).addPathPatterns(List.of("/v1/home/**"))
		.excludeHttpMethods(HttpMethod.POST);
		System.out.println("registry::::::::::" + registry);
	}

}
