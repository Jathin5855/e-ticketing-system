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
@Table(name="route")
public class Route {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops start_stop;
	
	@OneToOne(cascade = CascadeType.ALL)
	private Stops end_stop;
	
	@Column(name="sequence",nullable = false)
	private String sequence;
	
	@Column(name="mile_from_stop",nullable = false)
	private int total_miles;
	

	public Route(String sequence) {
		super();
		this.sequence = sequence;
	}




	public Route(Stops start_stop, Stops end_stop, String sequence, int total_miles) {
		super();
		this.start_stop = start_stop;
		this.end_stop = end_stop;
		this.sequence = sequence;
		this.total_miles = total_miles;
	}

	
	

	public Route(Long id) {
		super();
		this.id = id;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Stops getStart_stop() {
		return start_stop;
	}

	public void setStart_stop(Stops start_stop) {
		this.start_stop = start_stop;
	}

	public Stops getEnd_stop() {
		return end_stop;
	}

	public void setEnd_stop(Stops end_stop) {
		this.end_stop = end_stop;
	}

	public String getSequence() {
		return sequence;
	}

	public void setSequence(String sequence) {
		this.sequence = sequence;
	}

	public int getTotal_miles() {
		return total_miles;
	}

	public void setTotal_miles(int total_miles) {
		this.total_miles = total_miles;
	}

}
