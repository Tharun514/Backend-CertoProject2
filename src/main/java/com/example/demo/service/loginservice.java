package com.example.demo.service;

import java.util.List;

import com.example.demo.models.login;

public interface loginservice {
	public String add(login l); //single data adding
	public List<login> getall(); //multiple data taking
	public String delete(String email); //single data deleting
	public login getby(String email); //single data taking
	public String update(login l,String email); //single data updating
	public List<login> adddatas(List<login> l); //multiple data adding
	
	
}
