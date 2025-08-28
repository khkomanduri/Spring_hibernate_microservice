package com.vehicle.insurance.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.vehicle.insurance.service.InsuredObjectService;

@Configuration
public class InsuredObjectConfig {

	
	@Bean
	public InsuredObjectService insuredObjectBean() {
		return new InsuredObjectService();
	}
	
	@Bean
	public ModelMapper modelMapperBean() {
		return new ModelMapper();
	}
}
