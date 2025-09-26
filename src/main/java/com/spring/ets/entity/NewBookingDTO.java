package com.spring.ets.entity;

import java.util.ArrayList;
import java.sql.Date;

public class NewBookingDTO {
	
	private Long id;
	private ArrayList<String> selectedOptions;
	private String fromStop;
	private String toStop;
	private Date date;
	private Long fromId;
	private Long toId;

	public NewBookingDTO() {
		selectedOptions =new ArrayList<>();
	}

	
	
	public Long getFromId() {
		return fromId;
	}



	public void setFromId(Long fromId) {
		this.fromId = fromId;
	}



	public Long getToId() {
		return toId;
	}



	public void setToId(Long toId) {
		this.toId = toId;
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



	public Date getDate() {
		return date;
	}



	public void setDate(Date date) {
		this.date = date;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public ArrayList<String> getSelectedOptions() {
		return selectedOptions;
	}

	public void setSelectedOptions(ArrayList<String> selectedOptions) {
		this.selectedOptions = selectedOptions;
	}

	
	

}
