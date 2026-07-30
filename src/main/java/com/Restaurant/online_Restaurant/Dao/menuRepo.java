package com.Restaurant.online_Restaurant.Dao;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Restaurant.online_Restaurant.Model.CategoryDTO;
import com.Restaurant.online_Restaurant.Model.menuItem;



@Repository
public interface menuRepo extends JpaRepository<menuItem,Long> {

	List<menuItem> findByrestaurantId(Long restaurantId);



	List<menuItem> findByrestaurantIdAndIsVeg(Long restaurantId, boolean b);
	
	
	@Query("SELECT DISTINCT m.category FROM menuItem m WHERE m.isAvailable = true")
    List<String> getAllCategories();
	
	
	@Query("""
			SELECT new com.Restaurant.online_Restaurant.Model.CategoryDTO(
			m.category,
			m.imageUrl
			)
			FROM menuItem m
			GROUP BY m.category,m.imageUrl
			""")
			List<CategoryDTO> findCategoriesWithImages();

	List<menuItem> findByCategoryIgnoreCase(String category);
}
