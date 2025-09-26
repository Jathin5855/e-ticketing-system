package com.spring.ets.entity;


import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;
import javax.persistence.Table;


@Entity
@Table(name="trip")
public class Trip {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops pickup;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops drop;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Schedule schedule;
	
	@Column(name="amount",nullable = false)
	private int amount;

	public Trip(Long id, Stops pickup, Stops drop, Schedule schedule) {
		super();
		this.id = id;
		this.pickup = pickup;
		this.drop = drop;
		this.schedule = schedule;
	}

	
	public Trip(Long id) {
		super();
		this.id = id;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Stops getPickup() {
		return pickup;
	}

	public void setPickup(Stops pickup) {
		this.pickup = pickup;
	}

	public Stops getDrop() {
		return drop;
	}

	public void setDrop(Stops drop) {
		this.drop = drop;
	}

	public Schedule getSchedule() {
		return schedule;
	}

	public void setSchedule(Schedule schedule) {
		this.schedule = schedule;
	}


	public int getAmount() {
		return amount;
	}


	public void setAmount(int amount) {
		this.amount = amount;
	}

	
	
}
