package com.vehicle.insurance.service;
import java.util.Optional;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;

import com.vehicle.insurance.entity.VehicleRequest;
import com.vehicle.insurance.repository.InsuredObjectRepo;
import com.vehicle.insurance.response.InsuredObjectResponse;
public class InsuredObjectService {
	
	@Autowired
	private InsuredObjectRepo insuredObjectRepo;
	
	@Autowired
	private ModelMapper mapper;
	
	public InsuredObjectResponse getInsuredObjectById(int id) {
		Optional<VehicleRequest> insuredObject = insuredObjectRepo.findById(id);
		InsuredObjectResponse insuredObjectResponse = mapper.map(insuredObject, InsuredObjectResponse.class);
		return insuredObjectResponse;
	}

}
