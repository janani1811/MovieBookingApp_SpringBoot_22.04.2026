package com.example.movie.jpa.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;


@Entity
public class Member {

    @Id
    private int memberId;

    @NotBlank
    private String name;

    @Email
    private String email;

    @NotBlank
    private String mobileNo;

    @NotBlank
    private String city;

    @Size(min = 5)
    private String password;

  
    public Member() 
    {
    	
    }

    public Member(int memberId, String name, String email, String mobileNo, String city, String password) {
        this.memberId = memberId;
        this.name = name;
        this.email = email;
        this.mobileNo = mobileNo;
        this.city = city;
        this.password = password;
    }

	public int getMemberId() {
		return memberId;
	}

	public void setMemberId(int memberId) {
		this.memberId = memberId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobileNo() {
		return mobileNo;
	}

	public void setMobileNo(String mobileNo) {
		this.mobileNo = mobileNo;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

    
}