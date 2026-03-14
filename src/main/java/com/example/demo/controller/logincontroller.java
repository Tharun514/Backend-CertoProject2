package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.models.login;
import com.example.demo.service.loginservice;
@CrossOrigin("http://localhost:4200") 
@RestController 
@RequestMapping("/api/v1/")
public class logincontroller {
	@Autowired
	loginservice ser;
	@PostMapping("/login")
	public String add(@RequestBody login l) {
		return ser.add(l); //single data adding
	}
	@GetMapping("/logindatas")
	public List<login> getall() {
		return ser.getall(); //multiple data taking
	}
	@DeleteMapping("/login/{email}")
	public String delete(@PathVariable String email) {
		return ser.delete(email); //single data deleting
	}
	@GetMapping("/logindata/{email}")
	public login getby(@PathVariable String email) {
		return ser.getby(email); //single data taking
	}
	@PutMapping("/loginupdate/{email}")
	public String update(@RequestBody login l,@PathVariable String email) {
		return ser.update(l, email); //single data updating
	}
	@PostMapping("/logins")
	public List<login> adddatas(@RequestBody List<login> l) {
		return ser.adddatas(l); //multiple data adding 
	}
	
}
