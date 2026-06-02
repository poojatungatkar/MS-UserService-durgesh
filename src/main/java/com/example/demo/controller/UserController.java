package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.User;
import com.example.demo.service.UserService;

@RestController
@RequestMapping("/user")
public class UserController 
{
	@Autowired
	private UserService userService;
	
	//create
	
	@PostMapping("/add")
	public ResponseEntity<User> createUser( @RequestBody User user)
	{
		User user1= userService.saveUser(user);
		return ResponseEntity.status(HttpStatus.CREATED).body(user1);
		
	}
	
	//get single
	
	@GetMapping("/{userId}")
	public ResponseEntity<User> getUser(@PathVariable("userId") String userId) throws ResourceNotFoundException
	{
		User user1=userService.getUser(userId);
		return ResponseEntity.ok(user1);
	}
	
	//get All
	@GetMapping("/all")
	public ResponseEntity<List<User>> getAllUsers()
	{
		List<User>list=userService.getAllUsers();
		return ResponseEntity.ok(list);
		
	}
	
	@DeleteMapping("/{userid}")
	public ResponseEntity<String> deleteUser(@PathVariable("userId") String userId)
	{
		userService.deleteUser(userId);
		return new ResponseEntity<String>("user deleted..",HttpStatus.OK);
		
	}
}
