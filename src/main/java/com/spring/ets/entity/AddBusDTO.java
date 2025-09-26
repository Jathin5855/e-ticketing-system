package com.spring.ets.entity;

import java.sql.Date;

public class AddBusDTO {
	
	private String name;
	private String typeName;
	private String startTime;
	private String endTime;
	private int AC;
	private int sleeper;
	private float totalMiles;
	private float costPerMile;
	private int capacity;
	private String route;
	private Date startDate;
	private Date endDate;
	private String milesInfo;
	private Long serviceId;
	private Long serviceTypeId;
	private String serviceAndType;
	
	public AddBusDTO() {
		super();
	}
	
	
	public String getServiceAndType() {
		return serviceAndType;
	}


	public void setServiceAndType(String serviceAndType) {
		this.serviceAndType = serviceAndType;
	}


	public Long getServiceTypeId() {
		return serviceTypeId;
	}


	public void setServiceTypeId(Long serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}


	public Long getServiceId() {
		return serviceId;
	}


	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}


	public String getMilesInfo() {
		return milesInfo;
	}


	public void setMilesInfo(String milesInfo) {
		this.milesInfo = milesInfo;
	}


	public Date getStartDate() {
		return startDate;
	}


	public void setStartDate(Date startDate) {
		this.startDate = startDate;
	}


	public Date getEndDate() {
		return endDate;
	}


	public void setEndDate(Date endDate) {
		this.endDate = endDate;
	}


	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getTypeName() {
		return typeName;
	}

	public void setTypeName(String typeName) {
		this.typeName = typeName;
	}

	public String getStartTime() {
		return startTime;
	}

	public void setStartTime(String startTime) {
		this.startTime = startTime;
	}

	public String getEndTime() {
		return endTime;
	}

	public void setEndTime(String endTime) {
		this.endTime = endTime;
	}

	public int getAC() {
		return AC;
	}

	public void setAC(int aC) {
		AC = aC;
	}

	public int getSleeper() {
		return sleeper;
	}

	public void setSleeper(int sleeper) {
		this.sleeper = sleeper;
	}

	public float getTotalMiles() {
		return totalMiles;
	}

	public void setTotalMiles(float totalMiles) {
		this.totalMiles = totalMiles;
	}

	public float getCostPerMile() {
		return costPerMile;
	}

	public void setCostPerMile(float costPerMile) {
		this.costPerMile = costPerMile;
	}

	public String getRoute() {
		return route;
	}

	public void setRoute(String route) {
		this.route = route;
	}

	
	
	
}
