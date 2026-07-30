package com.Restaurant.online_Restaurant.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.Review;

public interface ReviewRepo extends JpaRepository<Review,Long> {

	List<Review> findByRestaurantId(Long restaurantId);

}
