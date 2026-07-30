package com.Restaurant.online_Restaurant.Service;

import java.time.LocalDateTime;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.ReviewRepo;
import com.Restaurant.online_Restaurant.Model.Review;


@Service
public class ReviewService {
	
	@Autowired
	private ReviewRepo reviewRepo;

	public Review addReview(Review review) {
		// TODO Auto-generated method stub
		review.setCreatedAt(LocalDateTime.now());
		
		return reviewRepo.save(review);
	}

	public List<Review> getRestaurantReviews(Long restaurantId) {
		// TODO Auto-generated method stub
		return reviewRepo.findByRestaurantId(restaurantId);
	} 
	
	
	public List<Review> getAllReviews(){

	    return reviewRepo.findAll();

	}

}
