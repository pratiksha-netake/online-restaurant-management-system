package com.Restaurant.online_Restaurant.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.RestaurantRepo;
import com.Restaurant.online_Restaurant.Model.Restaurant;



@Service
public class RestaurantService {


	@Autowired
	private  RestaurantRepo restaurantRepository;


	public Restaurant addRestaurant(Restaurant restaurant) {		
		return restaurantRepository.save(restaurant);
	}


	public List<Restaurant> getAllRestaurant() {
	
		return  restaurantRepository.findAll();
	}


	public Restaurant getRestaurantById(Long id) {
		Optional<Restaurant> restaurant = restaurantRepository.findById(id);
		
		if(restaurant.isPresent()) {
			return restaurant.get();
		}else {
			throw new RuntimeException("Restaurant not found with id: "+id);
		}
	}


	public Restaurant updateRestaurant(Long id, Restaurant restaurant) {
		
		Restaurant existingRestaurant = restaurantRepository.findById(id)
				.orElseThrow(()-> new RuntimeException(" Restaurant not found "));
		
		existingRestaurant.setName(restaurant.getName());
		existingRestaurant.setAddress(restaurant.getAddress());
		existingRestaurant.setDescription(restaurant.getDescription());
		existingRestaurant. setPhone(restaurant.getPhone());
		existingRestaurant.setCuisine(restaurant.getCuisine());
		existingRestaurant.setDeliveryFee(restaurant.getDeliveryFee());
		existingRestaurant.setDeliveryTime(restaurant.getDeliveryTime());
		existingRestaurant.setImageUrl(restaurant.getImageUrl());
		existingRestaurant.setOpeningTime(restaurant.getOpeningTime());
		existingRestaurant.setClosingTime(restaurant.getClosingTime());
		existingRestaurant.setOpen(restaurant.isOpen());
		existingRestaurant.setStatus(restaurant.getStatus());;
		
		return restaurantRepository.save(existingRestaurant);
	}

	

	public void deleteRestaurant(Long id) {
		
		
		Restaurant restaurant=restaurantRepository.findById(id)
				.orElseThrow(()->
				new RuntimeException ("Restaurant not found")
				);
		
		restaurantRepository.delete(restaurant);
		
	}
	
	
	




	public Restaurant updateRestaurantStatus(Long id, boolean isOpen) {
		Restaurant restaurant = restaurantRepository.findById(id)
				.orElseThrow(()->
				new RuntimeException("Restaurant not found"));
				
				 restaurant.setOpen(isOpen);
				 
				 return restaurantRepository.save( restaurant);
		
	}


	public List<Restaurant> searchRestaurantByName(String name) {
		// TODO Auto-generated method stub
		return restaurantRepository.findByNameContainingIgnoreCase(name);
	}


	public List<Restaurant> findByCuisineContainingIgnoreCase(String cuisine){
		// TODO Auto-generated method stub
		return restaurantRepository
				.findByCuisineContainingIgnoreCase(cuisine);
	}


	public List<Restaurant> searchRestaurantByLocation(String address) {
		// TODO Auto-generated method stub
		return restaurantRepository.findByAddressContainingIgnoreCase(address);
	}


	public List<Restaurant> findNearByRestaurants(Double lat, Double lng, Double radius) {
		// TODO Auto-generated method stub
		List<Restaurant> allRestaurants = restaurantRepository.findAll();
		
		List<Restaurant> nearByRestaurants= new ArrayList<>();
		
		for(Restaurant restaurant:allRestaurants) {
			
			double distance = calculateDistance(
					lat,
					lng,
					restaurant.getLatitude(),
					restaurant.getLongitude()
					);
			
			if(distance<=radius) {
				nearByRestaurants.add(restaurant);
				
			}
		}
		
		return nearByRestaurants;
	}


	private double calculateDistance(Double lat, Double lng, Double latitude, Double longitude) {
		
		final int EARTH_RADIUS=6371;
		
		double latDistance=Math.toRadians(latitude-lat);
		
		double lonDistance=Math.toRadians(longitude-lng);
		
		double a = 
				Math.sin(latDistance/2)
				* Math.sin(latDistance/2)
				
				+
				Math.cos(Math.toRadians(lat))
				*Math.cos(Math.toRadians(latitude))
				
				*
				
				Math.sin( lonDistance/2)
				*Math.sin(lonDistance/2);
		
		double c =
				2*Math.atan2(
						Math.sqrt(a),
						Math.sqrt(1-a)
						);
		
		return EARTH_RADIUS*c;
		
	}


	public List<Restaurant> searchAllRestaurants(String keyword) {

	    return restaurantRepository
	            .findByNameContainingIgnoreCaseOrCuisineContainingIgnoreCaseOrAddressContainingIgnoreCase(
	                    keyword,
	                    keyword,
	                    keyword
	            );
	}
	
}


