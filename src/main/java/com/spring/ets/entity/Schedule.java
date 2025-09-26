package com.spring.ets.entity;


import java.sql.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;

@Entity
@Table(name="schedule")
public class Schedule {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
		
	@Column(name="arrival_time",nullable = false)
	private String arrivalTime;
	
	@Column(name="departure_time",nullable = false)
	private String departureTime;
	
	@Column(name="start_date",nullable = false)
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date start_date;
	
	@Column(name="end_date",nullable = false)
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date end_date;
	
	@Column(name="booking_count",nullable = false)
	private String bookingCount;
	
	

	public Schedule(String bookingCount) {
		super();
		this.bookingCount = bookingCount;
	}

	public Schedule(Long id, String arrivalTime, String departureTime, Date start_date, Date end_date,
			String bookingCount) {
		super();
		this.id = id;
		this.arrivalTime = arrivalTime;
		this.departureTime = departureTime;
		this.start_date = start_date;
		this.end_date = end_date;
		this.bookingCount = bookingCount;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getArrivalTime() {
		return arrivalTime;
	}

	public void setArrivalTime(String arrivalTime) {
		this.arrivalTime = arrivalTime;
	}

	public String getDepartureTime() {
		return departureTime;
	}

	public void setDepartureTime(String departureTime) {
		this.departureTime = departureTime;
	}

	public Date getStart_date() {
		return start_date;
	}

	public void setStart_date(Date start_date) {
		this.start_date = start_date;
	}

	public Date getEnd_date() {
		return end_date;
	}

	public void setEnd_date(Date end_date) {
		this.end_date = end_date;
	}

	public String getBookingCount() {
		return bookingCount;
	}

	public void setBookingCount(String bookingCount) {
		this.bookingCount = bookingCount;
	}

	
}
