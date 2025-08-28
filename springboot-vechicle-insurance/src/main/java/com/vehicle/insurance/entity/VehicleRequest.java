package com.vehicle.insurance.entity;

import jakarta.persistence.*;
@Entity
@Table(name = "vehicle_request")
public class VehicleRequest {
	public VehicleRequest() {}
	public int getInsuredId() {
		return insuredId;
	}
	public void setInsuredId(int insuredId) {
		this.insuredId = insuredId;
	}
	@Column(name = "UnderWriterFlag") 
	boolean underWriterFlag;
	public boolean getUnderWriterFlag() {
		return underWriterFlag;
	}
	public void setUnderWriterFlag(boolean underWriterFlag) {
		this.underWriterFlag = underWriterFlag;
	}
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "InsuredId")
	private int insuredId;
	@Column(name = "VehicleMake") 
    private String vehicleMake;
	@Column(name = "VehicleModel") 
    private String vehicleModel;
	@Column(name = "VehicleVariant") 
    private String vehicleVariant;

    public VehicleRequest(boolean underWriterFlag, int insuredId, String vehicleMake, String vehicleModel,
			String vehicleVariant, String dateOfFirstPurchase) {
		super();
		this.underWriterFlag = false;
		this.insuredId = insuredId;
		this.vehicleMake = vehicleMake;
		this.vehicleModel = vehicleModel;
		this.vehicleVariant = vehicleVariant;
		this.dateOfFirstPurchase = dateOfFirstPurchase;
	}
    @Column(name = "DateOfFirstPurchase") 
    private String dateOfFirstPurchase;

    // Getters and setters
    public String getVehicleMake() {
        return vehicleMake;
    }
    public void setVehicleMake(String vehicleMake) {
        this.vehicleMake = vehicleMake;
    }
    public String getVehicleModel() {
        return vehicleModel;
    }
    public void setVehicleModel(String vehicleModel) {
        this.vehicleModel = vehicleModel;
    }
    public String getVehicleVariant() {
        return vehicleVariant;
    }
    public void setVehicleVariant(String vehicleVariant) {
        this.vehicleVariant = vehicleVariant;
    }
    public String getDateOfFirstPurchase() {
        return dateOfFirstPurchase;
    }
    public void setDateOfFirstPurchase(String dateOfFirstPurchase) {

    	
        this.dateOfFirstPurchase = dateOfFirstPurchase;
    }
    
   
}
    
    

