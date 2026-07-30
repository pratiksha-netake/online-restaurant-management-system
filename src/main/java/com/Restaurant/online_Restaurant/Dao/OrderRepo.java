package com.Restaurant.online_Restaurant.Dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.Order;

public interface OrderRepo extends JpaRepository <Order,Long>{

	List<Order> findByUserId(Long userId);

	

}
