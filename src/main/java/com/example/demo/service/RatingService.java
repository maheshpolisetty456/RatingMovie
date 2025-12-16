package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entity.Rating;
import com.example.demo.exception.NotFountException;
import com.example.demo.repository.RatingRepository;

@Service
public class RatingService {

	@Autowired
	private RatingRepository ratingRepository;
	
	public Rating updateAverage(String name, double stars) {
		Rating rating = ratingRepository.findByName(name);
		
		if(rating == null) {
			rating  = new Rating();
			rating.setName(name);
			rating.setAvgRating(stars);
			rating.setCount(1);
		}else {
			int count =rating.getCount();
			double newAverage = (rating.getAvgRating() * count + stars)/(count+1);
			
			rating.setAvgRating(newAverage);
			rating.setCount(++count);
		}
		
		return ratingRepository.save(rating);
	}
	
	public Rating fetchingRating(String name) {
		 Rating rating=ratingRepository.findByName(name);
		 if(rating  == null) {
			 throw new NotFountException("Movie not foud with "+name);
		 }
		 return rating;
	}
}
