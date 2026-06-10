package com.prasad.demo.entity;

public class LoginForm {
	String uid ; 
	String pwd ; 
	public LoginForm() {
		
	}
	
	
	public LoginForm(String uid, String pwd) {
		super();
		this.uid = uid;
		this.pwd = pwd;
	}


	public String getUid() {
		return uid;
	}
	public void setUid(String uid) {
		this.uid = uid;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	
	
	

}
