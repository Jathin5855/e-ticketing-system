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
@Table(name="miles")
public class Miles {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops stop1;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops stop2;
	
	@Column(name="mile_from_stop",nullable = false)
	private int miles;

	public Miles(Stops stop1, Stops stop2, int miles) {
		super();
		this.stop1 = stop1;
		this.stop2 = stop2;
		this.miles = miles;
	}

	
	public Miles(int miles) {
		super();
		this.miles = miles;
	}


	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Stops getStop1() {
		return stop1;
	}

	public void setStop1(Stops stop1) {
		this.stop1 = stop1;
	}

	public Stops getStop2() {
		return stop2;
	}

	public void setStop2(Stops stop2) {
		this.stop2 = stop2;
	}

	public int getMiles() {
		return miles;
	}

	public void setMiles(int miles) {
		this.miles = miles;
	}
	
	

}
