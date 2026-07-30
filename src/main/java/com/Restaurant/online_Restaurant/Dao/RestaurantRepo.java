package com.Restaurant.online_Restaurant.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Restaurant.online_Restaurant.Model.Restaurant;



@Repository
public interface RestaurantRepo extends JpaRepository<Restaurant,Long>{

	List<Restaurant> findByNameContainingIgnoreCase(String name);

	List<Restaurant> findByAddressContainingIgnoreCase(String address);
	
	List<Restaurant>
	findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCaseOrAddressContainingIgnoreCase(
	        String name,
	        String cuisine,
	        String address
	);
	
	List<Restaurant> findByCuisineContainingIgnoreCase(String cuisine);
}
