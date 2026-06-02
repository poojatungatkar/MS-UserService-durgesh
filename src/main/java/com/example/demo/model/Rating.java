package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Rating 
{
	private String ratingId;
	private String hotelId;
	private String userId;
	private int rating;
	private String feedback;
	private Hotel hotel;
}
