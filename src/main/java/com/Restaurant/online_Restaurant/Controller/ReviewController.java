package com.Restaurant.online_Restaurant.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.Review;
import com.Restaurant.online_Restaurant.Service.ReviewService;

@RestController
@RequestMapping("/reviews")
public class ReviewController {
	
	@Autowired
	private ReviewService reviewService;
	
	@PostMapping
	public ResponseEntity<Review> addReview(
			@RequestBody Review review
			){
		
		return ResponseEntity.ok(reviewService.addReview(review));
	}
	
	@GetMapping("/restaurant/{restaurantId}")
	public ResponseEntity<List<Review>> getRestaurantReviews(
			@PathVariable Long restaurantId
			){
		
		return ResponseEntity.ok(reviewService.getRestaurantReviews(restaurantId));
	}
	
	@GetMapping
	public List<Review> getAllReviews(){

	    return reviewService.getAllReviews();

	}


}
