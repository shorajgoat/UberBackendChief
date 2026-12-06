package com.UberBackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class UserRequestDto {
	@NotBlank @Size(max=20) private  String phoneNo;
	@Email @NotBlank private  String email;
	@NotBlank @Size(max=100) private String name;
	@NotBlank @Size(min=6,max=100) private  String password;
	
public UserRequestDto() {
	
}
	public UserRequestDto(String phoneNo, String email, String name, String password) {
		
		this.phoneNo = phoneNo;
		this.email = email;
		this.name = name;
		this.password = password;
	}
	public String getPhoneNo() {
		return phoneNo;
	}
	public void setPhoneNo(String phoneNo) {
		this.phoneNo = phoneNo;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	

}
