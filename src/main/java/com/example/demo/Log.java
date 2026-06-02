package com.example.demo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="logs")
public class Log {
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	private String content;
	private Integer userId;
	
	//getterCsetter
	public Integer getId() {return id;}
	public void setId(Integer id) {this.id=id;}
	
	public String getContent() {return content;}
	public void setContent(String content) {this.content=content;}
	
	public Integer getUserId() {return userId;}
	public void setUserId(Integer userId) {this.userId=userId;}
}
