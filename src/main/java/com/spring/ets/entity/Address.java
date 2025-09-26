package com.spring.ets.entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.springframework.beans.factory.annotation.Autowired;

@Entity
@Table(name="address")
public class Address {
	
	@Autowired
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(name="hno",nullable = false)
	private String hNo;
	
	@Column(name="street_name",nullable = false)
	private String streetName;
	
	@Column(name="street_type",nullable = false)
	private String streetType;
	
	@Column(name="zip_code",nullable = false)
	private Long zipCode;

	public Address(String hNo, String streetName, String streetType, Long zipCode) {
		super();
		this.hNo = hNo;
		this.streetName = streetName;
		this.streetType = streetType;
		this.zipCode = zipCode;
	}
	
	

	public Address() {
		super();
	}

	

	public Address(Long id) {
		super();
		this.id = id;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String gethNo() {
		return hNo;
	}

	public void sethNo(String hNo) {
		this.hNo = hNo;
	}

	public String getStreetName() {
		return streetName;
	}

	public void setStreetName(String streetName) {
		this.streetName = streetName;
	}

	public String getStreetType() {
		return streetType;
	}

	public void setStreetType(String streetType) {
		this.streetType = streetType;
	}

	public Long getZipCode() {
		return zipCode;
	}

	public void setZipCode(Long zipCode) {
		this.zipCode = zipCode;
	}
	
}
