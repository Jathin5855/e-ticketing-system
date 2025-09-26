package com.spring.ets.entity;

import java.util.Date;

public class BusDetails {
	
	private String fromStop;
	private String toStop;	
	private String serviceName;
	private String serviceType;
	private int price;
	private String startTime;
	private String endTime;
	private Date date;
	private Long id;
	private Long serviceId;
	private Long serviceTypeId;
	private Long scheduleId;
	private Long routeId;
	private String serviceAndType;
	
	public BusDetails() {
		super();
	}

	
	
	public String getServiceAndType() {
		return serviceAndType;
	}



	public void setServiceAndType(String serviceAndType) {
		this.serviceAndType = serviceAndType;
	}



	public BusDetails( Long serviceId,String serviceName, Long serviceTypeId,String serviceType) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.serviceId = serviceId;
		this.serviceTypeId = serviceTypeId;
	}



	public BusDetails(String serviceName, String serviceType, int price, String startTime, String endTime,
			Long serviceId, Long serviceTypeId,Date date,Long scheduleId) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.price = price;
		this.startTime = startTime;
		this.endTime = endTime;
		this.serviceId = serviceId;
		this.serviceTypeId = serviceTypeId;
		this.date = date;
		this.scheduleId = scheduleId;
	}

	
	public BusDetails(String serviceName, String serviceType, int price, String startTime, String endTime,
			Long serviceId, Long serviceTypeId,Date date,Long scheduleId,Long routeId) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.price = price;
		this.startTime = startTime;
		this.endTime = endTime;
		this.serviceId = serviceId;
		this.serviceTypeId = serviceTypeId;
		this.date = date;
		this.scheduleId = scheduleId;
		this.routeId = routeId;
	}


	public BusDetails(String serviceName, String serviceType, int price, String startTime, String endTime,
			Long serviceId, Long serviceTypeId) {
		super();
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.price = price;
		this.startTime = startTime;
		this.endTime = endTime;
		this.serviceId = serviceId;
		this.serviceTypeId = serviceTypeId;
	}




	public BusDetails(String fromStop, String toStop, String serviceName, String serviceType, int price,
			String startTime, String endTime, Date date, Long id, Long serviceId, Long serviceTypeId) {
		super();
		this.fromStop = fromStop;
		this.toStop = toStop;
		this.serviceName = serviceName;
		this.serviceType = serviceType;
		this.price = price;
		this.startTime = startTime;
		this.endTime = endTime;
		this.date = date;
		this.id = id;
		this.serviceId = serviceId;
		this.serviceTypeId = serviceTypeId;
	}

	

	public Long getRouteId() {
		return routeId;
	}

	public void setRouteId(Long routeId) {
		this.routeId = routeId;
	}

	public Long getScheduleId() {
		return scheduleId;
	}

	public void setScheduleId(Long scheduleId) {
		this.scheduleId = scheduleId;
	}

	public String getFromStop() {
		return fromStop;
	}



	public void setFromStop(String fromStop) {
		this.fromStop = fromStop;
	}



	public String getToStop() {
		return toStop;
	}



	public void setToStop(String toStop) {
		this.toStop = toStop;
	}



	public String getServiceName() {
		return serviceName;
	}



	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}



	public String getServiceType() {
		return serviceType;
	}



	public void setServiceType(String serviceType) {
		this.serviceType = serviceType;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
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



	public Date getDate() {
		return date;
	}



	public void setDate(Date date) {
		this.date = date;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public Long getServiceId() {
		return serviceId;
	}



	public void setServiceId(Long serviceId) {
		this.serviceId = serviceId;
	}



	public Long getServiceTypeId() {
		return serviceTypeId;
	}



	public void setServiceTypeId(Long serviceTypeId) {
		this.serviceTypeId = serviceTypeId;
	}
	
	
	
}
