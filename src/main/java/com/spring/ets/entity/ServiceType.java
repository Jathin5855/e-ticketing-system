package com.spring.ets.entity;

import java.util.Collection;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name="service_type")
public class ServiceType {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
		
	@Column(name="name",nullable = false)
	private String name;
	
	@Column(name="ac",nullable = false)
	private String AC;
	
	@Column(name="sleeper",nullable = false)
	private String sleeper;
	
	@Column(name="capacity",nullable = false)
	private int capacity;
	
	@Column(name="cost_per_mile",nullable = false)
	private int costPerMile;

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="service_type_id",referencedColumnName="id")
	private Collection<Schedule> schedule;
	

	public ServiceType(String name, String aC, String sleeper, int capacity, int costPerMile) {
		super();
		this.name = name;
		AC = aC;
		this.sleeper = sleeper;
		this.capacity = capacity;
		this.costPerMile = costPerMile;
	}

	
	public Collection<Schedule> getSchedule() {
		return schedule;
	}


	public void setSchedule(Collection<Schedule> schedule) {
		this.schedule = schedule;
	}


	public ServiceType(Long id) {
		super();
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	

	public String getAC() {
		return AC;
	}

	public void setAC(String aC) {
		AC = aC;
	}

	public String getSleeper() {
		return sleeper;
	}

	public void setSleeper(String sleeper) {
		this.sleeper = sleeper;
	}

	public int getCapacity() {
		return capacity;
	}

	public void setCapacity(int capacity) {
		this.capacity = capacity;
	}

	public int getCostPerMile() {
		return costPerMile;
	}

	public void setCostPerMile(int costPerMile) {
		this.costPerMile = costPerMile;
	}

}
