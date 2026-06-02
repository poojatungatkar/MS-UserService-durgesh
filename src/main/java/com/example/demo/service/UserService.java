package com.example.demo.service;

import java.util.List;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.model.User;

public interface UserService 
{
	//create
	public User saveUser(User user);
	
	//get all user
	public List<User> getAllUsers();
	
	//get single user
	public User getUser(String userId) throws ResourceNotFoundException;
	
	//delete user
	public void deleteUser(String userId);
	
}
