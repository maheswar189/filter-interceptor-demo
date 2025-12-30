package com.example.filter_interceptor_demo.controller.interceptor;

import org.jspecify.annotations.Nullable;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

	 private static final Logger log =
	            LoggerFactory.getLogger(LoggingInterceptor.class);

	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {
		 log.info("PreHandle - URI: {}, RemotePort: {}",
		            request.getRequestURI(),
		            request.getRemotePort());
		/*
		 * StringBuilder body = new StringBuilder();
		 * 
		 * try (BufferedReader reader = request.getReader()) { String line; while ((line
		 * = reader.readLine()) != null) { body.append(line); } }
		 * 
		 * System.out.println("Request Body: " + body.toString());
		 */

		
			
			response.setHeader("name", "charan");
			response.setHeader("isValid", "true");
		

		return true;
	}

	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable ModelAndView modelAndView) throws Exception {
		
		log.info("PostHandle - URI: {}, Status: {}",
	            request.getRequestURI(),
	            response.getStatus());
	}

	public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler,
			@Nullable Exception ex) throws Exception {

		if (ex != null) {
	        log.error("Request completed with exception for URI: {}",
	                request.getRequestURI(), ex);
	    } else {
	        log.info("Request completed successfully for URI: {}",
	                request.getRequestURI());
	    }
	}
}
