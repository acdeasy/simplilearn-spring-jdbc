package com.simplilearn.spring.model;

import java.util.Date;

import org.springframework.format.annotation.DateTimeFormat;

public class User {

	// the attributes here reflect the USERS table in MySQLWorkbench
	int idUser;
	String firstName;
	String lastName;
	String username;
	String password;
	@DateTimeFormat(pattern = "yyyy-MM-dd")
	Date dob;
	String status;
		
	public User() {
	}
	
	public User (int idUser, String firstName, String lastName, String username, String password, Date dob, String status) {
		
		this.idUser = idUser;
		this.firstName = firstName;
		this.lastName = lastName;
		this.username = username;
		this.password = password;
		this.dob = dob;
		this.status = status;
	
	}

	public int getIdUser() {
		return idUser;
	}

	public void setIdUser(int idUser) {
		this.idUser = idUser;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public Date getDob() {
		return dob;
	}

	public void setDob(Date dob) {
		this.dob = dob;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}


}
