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
import javax.persistence.OneToOne;
import javax.persistence.Table;

@Entity
@Table(name="service")
public class BusService {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="name",nullable = false)
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="service_id",referencedColumnName="id")
	private Collection<ServiceType> serviceType;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Route route;

	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="service_id",referencedColumnName="id")
	private Collection<Schedule> schedule;

	public BusService(Long id, String name, Collection<ServiceType> serviceType, Route route,
			Collection<Schedule> schedule) {
		super();
		this.id = id;
		this.name = name;
		this.serviceType = serviceType;
		this.route = route;
		this.schedule = schedule;
	}

	
	
	public BusService(Long id, String name) {
		super();
		this.id = id;
		this.name = name;
	}



	public BusService(Long id) {
		super();
		this.id = id;
	}


	public BusService() {
		super();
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

	public Collection<ServiceType> getServiceType() {
		return serviceType;
	}

	public void setServiceType(Collection<ServiceType> serviceType) {
		this.serviceType = serviceType;
	}

	public Route getRoute() {
		return route;
	}

	public void setRoute(Route route) {
		this.route = route;
	}

	public Collection<Schedule> getSchedule() {
		return schedule;
	}

	public void setSchedule(Collection<Schedule> schedule) {
		this.schedule = schedule;
	}
	
	

}
