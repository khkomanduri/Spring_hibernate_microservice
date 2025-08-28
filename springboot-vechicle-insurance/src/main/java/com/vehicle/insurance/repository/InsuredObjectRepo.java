package com.vehicle.insurance.repository;


import org.springframework.data.jpa.repository.JpaRepository;

import com.vehicle.insurance.entity.VehicleRequest;
public interface InsuredObjectRepo extends JpaRepository<VehicleRequest, Integer> {

}
