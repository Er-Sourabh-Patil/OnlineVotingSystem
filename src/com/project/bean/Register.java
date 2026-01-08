package com.project.bean;

import java.util.Date;

public class Register {
	private String fName,lName,username,password,email,mobile,addhar,birthdate1;
     private Date birthdate;
     private int status,id;
   

	public Register(String email) {
		super();
		this.email = email;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}


	public Register(int id,String fName, String lName, String username, String password, String email, String mobile,String addhar, Date birthdate, int status) {
		super();
	    this.id=id;
		this.fName = fName;
		this.lName = lName;
		this.username = username;
		this.password = password;
		this.email = email;
		this.mobile = mobile;
		this.addhar = addhar;
		this.birthdate = birthdate;
		this.status=status;
	}

	
	public Register() {
		// TODO Auto-generated constructor stub
	}

	
	
	public String getBirthdate1() {
		return birthdate1;
	}



	public int getStatus() {
		return status;
	}


	public void setStatus(int status) {
		this.status = status;
	}


	public void setBirthdate1(String birthdate1) {
		this.birthdate1 = birthdate1;
	}



	public Date getBirthdate() {
		return birthdate;
	}



	public void setBirthdate(Date birthdate) {
		this.birthdate = birthdate;
	}



	public String getAddhar() {
		return addhar;
	}



	public void setAddhar(String addhar) {
		this.addhar = addhar;
	}



	public String getEmail() {
		return email;
	}


	public void setEmail(String email) {
		this.email = email;
	}


	public String getMobile() {
		return mobile;
	}



	public void setMobile(String mobile) {
		this.mobile = mobile;
	}



	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getlName() {
		return lName;
	}

	public void setlName(String lName) {
		this.lName = lName;
	}

	public String getfName() {
		return fName;
	}

	public void setfName(String fName) {
		this.fName = fName;
	}


	public int getStatus1() {
		// TODO Auto-generated method stub
		return 0;
	}

}
