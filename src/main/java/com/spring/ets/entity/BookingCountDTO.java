package com.spring.ets.entity;

import java.sql.Date;

public class BookingCountDTO {
	
	private Long id;
	private String serviceName;
	private String serviceType;
	private int count;
	private Date date;
	private Long adminId;
	
	
	
	public BookingCountDTO() {
		super();
	}
	
	
	
	
	public BookingCountDTO(String serviceName, String serviceType, int count, Date date) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.count = count;
		this.date = date;
	}
	
	public BookingCountDTO(String serviceName, String serviceType, int count, Date date, Long adminId) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.count = count;
		this.date = date;
		this.adminId = adminId;
	}




	public String getServiceType() {
		return serviceType;
	}
	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getServiceName() {
		return serviceName;
	}
	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}
	public int getCount() {
		return count;
	}
	public void setCount(int count) {
		this.count = count;
	}
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	public Long getAdminId() {
		return adminId;
	}
	public void setAdminId(Long adminId) {
		this.adminId = adminId;
	}
	
	

}
