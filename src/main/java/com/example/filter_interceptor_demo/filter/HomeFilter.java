package com.example.filter_interceptor_demo.filter;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
@Order(1)
public class HomeFilter extends OncePerRequestFilter{

	public static Logger log=LoggerFactory.getLogger(HomeFilter.class);
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {


		log.info("[MessageFilter]-Inside doFilter method");
		log.info("Local Port: "+request.getLocalPort());
		log.info("Server Name ::"+request.getServerName());
		
		log.info("Method Name::"+request.getMethod());
		log.info("Request URI::"+request.getRequestURI());
		log.info("Servlet Path::"+request.getServletPath());
		filterChain.doFilter(request, response);
	}

}
