package com.Restaurant.online_Restaurant.Service;


import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.menuRepo;
import com.Restaurant.online_Restaurant.Model.CategoryDTO;
import com.Restaurant.online_Restaurant.Model.menuItem;

@Service
public class menuService {
	
	@Autowired 
	private menuRepo menurepo;

	public menuItem addMenuItem(menuItem menuItem) {
		// TODO Auto-generated method stub
		return  menurepo.save( menuItem);
	}
	

	public List<menuItem> getAllMenuItems() {
		// TODO Auto-generated method stub
		return menurepo.findAll();
	}


	public List<menuItem> getMenuByRestaurant(Long restaurantId) {
		// TODO Auto-generated method stub
		return menurepo.findByrestaurantId(restaurantId);
	}


	public List<menuItem> getVegMenu(Long restaurantId) {
		// TODO Auto-generated method stub
		return menurepo.findByrestaurantIdAndIsVeg(
				restaurantId,true
				);
	}


	public menuItem updateMenuItem(Long id, menuItem menuItem) {
		menuItem existingItem = menurepo.findById(id)
				.orElseThrow(()->
				new RuntimeException("menu item not found")
				);
		
		existingItem.setName(menuItem.getName());
		existingItem.setDescription(menuItem.getDescription());
		existingItem.setPrice(menuItem.getPrice());
		existingItem.setImageUrl(menuItem.getImageUrl());
		existingItem.setCategory(menuItem.getCategory());
		existingItem.setIsVeg(menuItem.isIsVeg());
		existingItem.setAvailable(menuItem.isAvailable());
		
		return  menurepo.save(existingItem);
		
		
	}


	public void deleteMenuItem(Long id) {
		// TODO Auto-generated method stub
		menurepo.deleteById(id);
	}


	public menuItem updateAvailability(Long id, Boolean isAvailable) {
		menuItem item = menurepo.findById(id)
				.orElseThrow(()->
				new RuntimeException("menu item not found"));
			
		item.setAvailable( isAvailable);
		
		return menurepo.save(item);

 
	}
	
	
	public menuItem getMenuItemById(Long id){

	    return menurepo.findById(id)
	            .orElseThrow(()->
	                    new RuntimeException("Menu not found"));

	}
	
	
	public List<String> getAllCategories() {

	    return menurepo.getAllCategories();

	}
	
	public List<CategoryDTO> getCategoriesWithImages(){

	    return menurepo.findCategoriesWithImages();

	}
	
	
	public List<menuItem> getMenuByCategory(String category){

		return menurepo
		.findByCategoryIgnoreCase(category);

		}
	
	



	

	

}
