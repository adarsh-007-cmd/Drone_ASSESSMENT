package com.jsp.ViewModel;


import lombok.Getter;
import lombok.Setter;
@Setter
@Getter
public class ModelClass {


	    private String droneId;
	    private String droneName;
	    private int battery;
	    private String status;
	    private String location;
	    private double altitude;
	    private double speed;
	    private String lastUpdated;

	    
	    public ModelClass()
	    {
	    	
	    }
	    
	    public ModelClass(String droneId,String droneName ,int battery,String status,String location,double altitude,double speed,String lastUpdated)
	    {
	    	this.droneId = droneId;
	        this.droneName = droneName;
	        this.battery = battery;
	        this.status = status;
	        this.location = location;
	        this.altitude = altitude;
	        this.speed = speed;
	        this.lastUpdated = lastUpdated;
	    }
	    
	    public String getBatteryStatus() {

	        if (battery > 50) {
	            return "Healthy";
	        }

	        if (battery >= 20) {
	            return "Warning";
	        }

	        return "Critical";
	    }

	}


