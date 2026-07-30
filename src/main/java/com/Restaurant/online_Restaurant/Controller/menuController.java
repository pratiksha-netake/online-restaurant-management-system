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

import com.Restaurant.online_Restaurant.Model.CategoryDTO;
import com.Restaurant.online_Restaurant.Model.menuItem;
import com.Restaurant.online_Restaurant.Service.menuService;

@RestController
@RequestMapping("/menu")
public class menuController {
	
	
	@Autowired
	private menuService menuService;
	
	
	@PostMapping("/add")
	public ResponseEntity<menuItem> addMenuItem(
			@RequestBody menuItem menuItem
			){
		
		menuItem menuitem =  menuService.addMenuItem(menuItem);
		
		return new ResponseEntity<>(menuitem,HttpStatus.CREATED);
	}
	
	
	@GetMapping("/getAllMenuItems")
	public ResponseEntity<List<menuItem>> getAllMenuItems(){
		
		return ResponseEntity.ok(menuService.getAllMenuItems());
	}
	
	
	@GetMapping("/restaurant/{restaurantId}")
	public ResponseEntity<List<menuItem>> getMenuByRestaurant(
			@PathVariable Long restaurantId
			){
		return ResponseEntity.ok( menuService.getMenuByRestaurant(restaurantId));
	}
	
	
	@GetMapping("/restaurant/{restaurantId}/veg")
	public ResponseEntity<List<menuItem>> getVegMenu(
			@PathVariable Long restaurantId
			){
		return ResponseEntity.ok(menuService.getVegMenu(restaurantId));
	}
	
	
	@PutMapping("/{id}")
	public ResponseEntity<menuItem> updateMenuItem(
			@PathVariable Long id,
			@RequestBody menuItem menuItem
			){
		return ResponseEntity.ok(menuService.updateMenuItem(id,menuItem));
	}
	
	
	@DeleteMapping("{id}")
	public ResponseEntity<String> deleteMenuItem(@PathVariable Long id){
		menuService.deleteMenuItem(id);
		return ResponseEntity.ok("Menu Item deleted Successfully");
		
	}
	
	
	@PatchMapping("/{id}/availability")
	public ResponseEntity<menuItem> updateAvailability(
			@PathVariable Long id,
			@RequestParam Boolean isAvailable
			){
		
		
		return ResponseEntity.ok(menuService.updateAvailability(id,isAvailable));
		
	}
	
	
	
	
	
	@GetMapping("/{id}")
	public ResponseEntity<menuItem> getMenuItemById(
	        @PathVariable Long id){

	    return ResponseEntity.ok(
	            menuService.getMenuItemById(id));
	}
	
	
	@GetMapping("/categories")
	public ResponseEntity<List<CategoryDTO>> getCategories(){


	    return ResponseEntity.ok(
	        menuService.getCategoriesWithImages()
	    );

	}
	
	@GetMapping("/category/{category}")
	public ResponseEntity<List<menuItem>> getMenuByCategory(
	@PathVariable String category
	){


	return ResponseEntity.ok(
	menuService.getMenuByCategory(category)
	);


	}
	
	


}
