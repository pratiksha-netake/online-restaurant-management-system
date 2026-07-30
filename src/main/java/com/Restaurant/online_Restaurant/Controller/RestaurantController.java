package com.Restaurant.online_Restaurant.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
	import org.springframework.http.HttpStatus;
	import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
	import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.Restaurant;
import com.Restaurant.online_Restaurant.Service.RestaurantService;
	




import org.springframework.web.bind.annotation.RequestMethod;
@RestController
@RequestMapping("/restaurants")
public class RestaurantController {

		
		@Autowired
		private RestaurantService restaurantService;
		
		@PostMapping("/add")
		public ResponseEntity<Restaurant> addRestaurant(@RequestBody Restaurant restaurant){
			
			Restaurant savedRestaurant = restaurantService.addRestaurant(restaurant);
			
			return new ResponseEntity<>(savedRestaurant,HttpStatus.CREATED);
			
		}
		
		
		@GetMapping("/getAllRestaurant")
		public ResponseEntity<List<Restaurant>> getAllRestaurant(){
			
			List<Restaurant> restaurants = restaurantService.getAllRestaurant();
			
			return new ResponseEntity<>(restaurants,HttpStatus.OK);
			
		}
		
		@GetMapping("/{id}")
		public ResponseEntity<Restaurant> getRestaurantById(@PathVariable Long id){
			Restaurant restaurant = restaurantService. getRestaurantById(id);
			
			return new ResponseEntity<>(
					restaurant,HttpStatus.OK
					);
					
		}
		
		@PutMapping("/{id}")
		public ResponseEntity<Restaurant> updateRestaurant(
				
				@PathVariable Long id,
				@RequestBody Restaurant  restaurant
				){
			
			Restaurant updatedRestaurant = restaurantService.updateRestaurant(id,restaurant);
			
			return new ResponseEntity<>(
					updatedRestaurant,HttpStatus.OK
					);
			
		}
		
		
		@DeleteMapping("/{id}")
		public ResponseEntity<String> deleteRestaurant(
				@PathVariable Long id
				){
			
			restaurantService.deleteRestaurant(id);
			
			return new ResponseEntity<>("Restaurant deleted successfully",HttpStatus.OK);
		}
		
	
		
		@PatchMapping("/{id}/status")
		public ResponseEntity<Restaurant> updateRestaurantStatus(
				@PathVariable Long id,
				@RequestParam boolean isOpen
				){
			Restaurant updateRestaurant = restaurantService.updateRestaurantStatus(id,isOpen);
			
			return new ResponseEntity<>(updateRestaurant,HttpStatus.OK);
			
		}
		
		@GetMapping("/search")
		public ResponseEntity<List<Restaurant>> searchRestaurantByName(
				@RequestParam  String name
				){
			
			List<Restaurant> restaurants = restaurantService.searchRestaurantByName(name);
			
			return ResponseEntity.ok(restaurants);
				
				
			}
		
		@GetMapping("/cuisine")
		public ResponseEntity<List<Restaurant>> serachRestaurantByCuisine(
				@RequestParam String cuisine
				){
			
			List<Restaurant> restaurants = restaurantService.findByCuisineContainingIgnoreCase(cuisine);
			
			return ResponseEntity.ok(restaurants);
		}
		
		
		@GetMapping("/location")
		public ResponseEntity<List<Restaurant>> searchRestaurantByLocation(
				@RequestParam String address
				){
			
			List<Restaurant> restaurants = restaurantService.searchRestaurantByLocation(address);
			
			return ResponseEntity.ok(restaurants );
		}
		
		
		@GetMapping("/nearBy")
		public ResponseEntity<List<Restaurant>> getNearByRestaurants(
				
				@RequestParam Double lat,
				@RequestParam Double lng,
				@RequestParam Double radius
				){
			
			List<Restaurant> restaurants =  restaurantService.findNearByRestaurants(
					lat,
					lng,
					radius
					);
			
			return ResponseEntity.ok(restaurants );
		}
		
		
		
		@GetMapping("/searchAll")
		public ResponseEntity<List<Restaurant>> searchAllRestaurants(
		        @RequestParam String keyword) {
		    return ResponseEntity.ok(
		            restaurantService.searchAllRestaurants(keyword));
		}
}
				



