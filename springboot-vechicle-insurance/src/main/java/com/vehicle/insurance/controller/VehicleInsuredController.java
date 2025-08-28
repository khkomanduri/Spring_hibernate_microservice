package com.vehicle.insurance.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.vehicle.insurance.response.InsuredObjectResponse;
import com.vehicle.insurance.service.InsuredObjectService;

@RestController
public class VehicleInsuredController {

	@Autowired
	private InsuredObjectService insuredObjectService;
	
	 @GetMapping("/insurance/{id}")
	    private ResponseEntity<InsuredObjectResponse> getInsuredObjectDetails(@PathVariable("id") int id){
		InsuredObjectResponse  insuredObjectResponse =insuredObjectService.getInsuredObjectById(id);
		return ResponseEntity.status(HttpStatus.OK).body(insuredObjectResponse);
	 }
}
