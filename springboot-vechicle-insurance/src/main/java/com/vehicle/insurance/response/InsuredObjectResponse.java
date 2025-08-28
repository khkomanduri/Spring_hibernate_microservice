package com.vehicle.insurance.response;

public class InsuredObjectResponse {

	private int insuredId;
    public int getInsuredId() {
		return insuredId;
	}
	public void setInsuredId(int insuredId) {
		this.insuredId = insuredId;
	}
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
	public boolean isUnderWriterFlag() {
		return underWriterFlag;
	}
	public void setUnderWriterFlag(boolean underWriterFlag) {
		this.underWriterFlag = underWriterFlag;
	}
	public String getDateOfFirstPurchase() {
		return dateOfFirstPurchase;
	}
	public void setDateOfFirstPurchase(String dateOfFirstPurchase) {
		this.dateOfFirstPurchase = dateOfFirstPurchase;
	}
	private String vehicleMake;
    private String vehicleModel;
    private String vehicleVariant;
    boolean underWriterFlag;
    private String dateOfFirstPurchase;


}
