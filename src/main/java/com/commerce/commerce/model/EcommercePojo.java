package com.commerce.commerce.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class EcommercePojo {
	
	private String Name;
	private String email;  
	@Id
	private Integer phoneNumber; 
	private String password;
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Integer getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(Integer phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	@Override
	public String toString() {
		return "EcommercePojo [Name=" + Name + ", email=" + email + ", phoneNumber=" + phoneNumber + ", password="
				+ password + "]";
	}
	

}
