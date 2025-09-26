package com.spring.ets.entity;

import java.sql.Date;

public class DetailedBookingDTO {
    
    private Long bookingId;
    private String serviceName;
    private String serviceType;
    private String fromStop;
    private String toStop;
    private String routeDetails;
    private String userName;
    private String userEmail;
    private Date date;
    private int count;
    private Double price;
    private String startTime;
    private String endTime;
    
    public DetailedBookingDTO() {
        super();
    }
    
    public DetailedBookingDTO(Long bookingId, String serviceName, String serviceType, 
                             String fromStop, String toStop, String routeDetails,
                             String userName, String userEmail, Date date, 
                             int count, Double price, String startTime, String endTime) {
        super();
        this.bookingId = bookingId;
        this.serviceName = serviceName;
        this.serviceType = serviceType;
        this.fromStop = fromStop;
        this.toStop = toStop;
        this.routeDetails = routeDetails;
        this.userName = userName;
        this.userEmail = userEmail;
        this.date = date;
        this.count = count;
        this.price = price;
        this.startTime = startTime;
        this.endTime = endTime;
    }

    // Getters and Setters
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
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

    public String getRouteDetails() {
        return routeDetails;
    }

    public void setRouteDetails(String routeDetails) {
        this.routeDetails = routeDetails;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public int getCount() {
        return count;
    }

    public void setCount(int count) {
        this.count = count;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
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
}
