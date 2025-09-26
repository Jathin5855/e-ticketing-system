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
@Table(name="admin")
public class Admin {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Login login;
	
	@Column(name="name",nullable = false)
	private String name;
	
	@OneToMany(cascade = CascadeType.ALL)
	@JoinColumn(name="admin_id",referencedColumnName="id")
	private Collection<BusService> services;

	public Admin(Long id) {
		super();
		this.id = id;
	}

	public Admin(Long id, Login login, String name, Collection<BusService> services) {
		super();
		this.id = id;
		this.login = login;
		this.name = name;
		this.services = services;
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

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Collection<BusService> getServices() {
		return services;
	}

	public void setServices(Collection<BusService> services) {
		this.services = services;
	}
	
	

}
