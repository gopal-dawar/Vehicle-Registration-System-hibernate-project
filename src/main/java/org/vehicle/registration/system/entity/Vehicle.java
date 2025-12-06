package org.vehicle.registration.system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "vehicleinfo")
public class Vehicle {
	@Id
	private int id;
	private String ownerName;
	private String vehicleNumber;
	private String model;
	private int registrationYear;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getOwnerName() {
		return ownerName;
	}

	public void setOwnerName(String ownerName) {
		this.ownerName = ownerName;
	}

	public String getVehicleNumber() {
		return vehicleNumber;
	}

	public void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public int getRegistrationYear() {
		return registrationYear;
	}

	public void setRegistrationYear(int registrationYear) {
		this.registrationYear = registrationYear;
	}

	@Override
	public String toString() {
		return "Id : " + id + "\nOwnerName : " + ownerName + "\nVehicleNumber : " + vehicleNumber + "\nModel : " + model
				+ "\nRegistrationYear : " + registrationYear + "\n";
	}

}
