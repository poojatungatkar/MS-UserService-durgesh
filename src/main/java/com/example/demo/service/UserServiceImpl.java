package com.example.demo.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.external.service.HotelService;
import com.example.demo.model.Hotel;
import com.example.demo.model.Rating;
import com.example.demo.model.User;
import com.example.demo.repo.UserRepository;


@Service
public class UserServiceImpl implements UserService
{
	private Logger logger=LoggerFactory.getLogger(UserServiceImpl.class);
	
	@Autowired
	private UserRepository userRepo;
	
	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private HotelService hotelService;

	@Override
	public User saveUser(User user)
	{
		String randonUserId=UUID.randomUUID().toString();
		user.setUserId(randonUserId);
		return userRepo.save(user);
	}
	

	@Override
	public List<User> getAllUsers()
	{
		return userRepo.findAll();
	}

	@Override
	public User getUser(String userId) throws ResourceNotFoundException  
	{
//		Optional<User> user=userRepo.findById(userId);
//		if(user.isPresent())
//		{
//			return user.get();
//		}
//		else
//		{
//			throw new ResourceNotFoundException("User with this id is not found in db"+userId);
//		}
		
		User user=userRepo.findById(userId).orElseThrow(()->new ResourceNotFoundException("user not found with this userId : "));
		
		//fetch rating of the above user from RATING-SERVICE
		//http://localhost:8083/rating/user/fa6db188-c296-4956-ae9c-74d7800d0dc2
		
		Rating[] ratingOfUser =restTemplate.getForObject("http://RATING-SERVICE/rating/user/"+user.getUserId(),Rating[].class);
		
		List<Rating> ratings =Arrays.stream(ratingOfUser).toList();
		
		List<Rating> ratinglist=ratings.stream().map(rating ->{
			Hotel hotel=hotelService.getHotel(rating.getHotelId());
			rating.setHotel(hotel);
			return rating;
		}).collect(Collectors.toList()); 
		
		logger.info("{} ", ratings);
		user.setRatings(ratinglist);
		return user;
	}

	@Override
	public void deleteUser(String userId)
	{
		userRepo.deleteById(userId);
	}

	

}
