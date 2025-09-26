package com.spring.ets.entity;

public class ReconfigureDTO {
	
	private Long serviceId;
	private String serviceName;
	private int where;
	private String newStopName;
	private String stopName;
	
	
	public ReconfigureDTO() {
		super();
	}
	public ReconfigureDTO(Long serviceId, String serviceName, int where, String newStopName) {
		super();
		this.serviceId = serviceId;
		this.serviceName = serviceName;
		this.where = where;
		this.newStopName = newStopName;
	}
	
	public String getStopName() {
		return stopName;
	}
	public void setStopName(String stopName) {
		this.stopName = stopName;
	}
	public Long getServiceId() {
		return serviceId;
	}
	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public int getWhere() {
		return where;
	}
	public void setWhere(int where) {
		this.where = where;
	}
	public String getNewStopName() {
		return newStopName;
	}
	public void setNewStopName(String newStopName) {
		this.newStopName = newStopName;
	}
	
	

}
