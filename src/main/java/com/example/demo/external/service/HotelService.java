package com.example.demo.external.service;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.model.Hotel;

//HOTEL-SERVICE is the name of service which display in eureka server
@FeignClient("HOTEL-SERVICE")
public interface HotelService
{
	@GetMapping("/hotel/{hotelId}")
	public Hotel getHotel(@PathVariable String hotelId);
	
}
