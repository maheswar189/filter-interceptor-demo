package com.example.filter_interceptor_demo.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

@Component
public class MessageFilter implements Filter{

	public static Logger log=LoggerFactory.getLogger(MessageFilter.class);
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		
		log.info("[MessageFilter]-Inside doFilter method");
		log.info("Local Port: "+request.getLocalPort());
		log.info("Server Name ::"+request.getServerName());
		chain.doFilter(request, response);
		
	}

}
