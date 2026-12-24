package com.example.jobtracker;
import jakarta.persistence.*;
@Entity // Makes a table from this class
public class JobApplication {
 @Id  // Unique number for each row
 @GeneratedValue(strategy = GenerationType.IDENTITY) //Mysql fills that number itself
 private Long id;     // private string ... the columns
 private String company;
 private String role;
 private String status;
 public Long getId() {
	return id;
 }
 public void setId(Long id) {
	this.id = id;
 }
 public String getCompany() {
	return company;
 }
 public void setCompany(String company) {
	this.company = company;
 }
 public String getRole() {
	return role;
 }
 public void setRole(String role) {
	this.role = role;
 }
 public String getStatus() {
	return status;
 }
 public void setStatus(String status) {
	this.status = status;
 }
}  // this file is for describes what one application contains
 