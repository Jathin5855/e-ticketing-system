package com.spring.ets.entity;


import java.sql.Date;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;

import org.springframework.format.annotation.DateTimeFormat;


@Entity
@Table(name="booking")
public class Booking {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Login login;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Trip trip;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Customer customer ;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Schedule schedule;
	
	@OneToOne(cascade = CascadeType.ALL)
	private BookingStatus status ;
	
	@Column(name="price",nullable = false)
	private int price;

	@Column(name="seat_number",nullable = false)
	private int seatNumber;
	
	@Column(name="booked_on",nullable = false)
	@DateTimeFormat(pattern="dd/MM/yyyy")
	private Date bookedOn;


	public Booking() {
		super();
	}
	
	

	public Booking(Long id) {
		super();
		this.id = id;
	}



	public Booking(Long id, Login login, Trip trip, Customer customer, BookingStatus status, int price, int seatNumber,
			Date bookedOn, Schedule schedule) {
		super();
		this.id = id;
		this.login = login;
		this.trip = trip;
		this.customer = customer;
		this.status = status;
		this.price = price;
		this.seatNumber = seatNumber;
		this.bookedOn = bookedOn;
		this.schedule = schedule;
	}



	public Long getId() {
		return id;
	}



	public void setId(Long id) {
		this.id = id;
	}



	public Login getLogin() {
		return login;
	}



	public void setLogin(Login login) {
		this.login = login;
	}



	public Trip getTrip() {
		return trip;
	}



	public void setTrip(Trip trip) {
		this.trip = trip;
	}



	public Customer getCustomer() {
		return customer;
	}



	public void setCustomer(Customer customer) {
		this.customer = customer;
	}



	public BookingStatus getStatus() {
		return status;
	}



	public void setStatus(BookingStatus status) {
		this.status = status;
	}



	public int getPrice() {
		return price;
	}



	public void setPrice(int price) {
		this.price = price;
	}



	public int getSeatNumber() {
		return seatNumber;
	}



	public void setSeatNumber(int seatNumber) {
		this.seatNumber = seatNumber;
	}



	public Date getBookedOn() {
		return bookedOn;
	}



	public void setBookedOn(Date bookedOn) {
		this.bookedOn = bookedOn;
	}



	public Schedule getSchedule() {
		return schedule;
	}



	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}


	
	
}
