package com.example.filter_interceptor_demo.filter.config;

import org.springframework.boot.web.servlet.FilterRegistrationBean;
import org.springframework.context.annotation.Configuration;

import com.example.filter_interceptor_demo.filter.HomeFilter;
import com.example.filter_interceptor_demo.filter.MessageFilter;

@Configuration
public class FilterConfiguration {
	
	private final HomeFilter homeFilter;
	
	private FilterConfiguration(HomeFilter homeFilter)
	{
		this.homeFilter=homeFilter;
	}
	/*public FilterRegistrationBean<HomeFilter> registrationBean()
	{
		FilterRegistrationBean<MessageFilter> registrationBean=new FilterRegistrationBean<MessageFilter>();
		registrationBean.setOrder(1);
		
	}*/

}
