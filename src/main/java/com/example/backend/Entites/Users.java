package com.example.backend.Entites;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Users {
   @Id
   private String username;
   private String password;
   private int enabled =1;
   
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
public int getEnabled() {
	return enabled;
}
public void setEnabled(int enabled) {
	this.enabled = enabled;
}
}
