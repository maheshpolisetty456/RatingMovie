package com.example.demo.controller;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.entity.Rating;
import com.example.demo.entity.RatingRequest;
import com.example.demo.service.RatingService;

@RestController
public class RatingController {

	@Autowired
	private RatingService ratingService;
	
	
	@GetMapping("/fetching/{name}")
	public ResponseEntity<Rating> fetchRating(@PathVariable String name){
		Rating rating =ratingService.fetchingRating(name);
		
		return ResponseEntity.ok(rating);
	}
	
	@PostMapping("/adding")
	public ResponseEntity<Rating> updateRating(@RequestBody RatingRequest request){
		Rating rating = ratingService.updateAverage(request.getName(), request.getStars());
		
		return ResponseEntity.ok(rating);
	}
}
