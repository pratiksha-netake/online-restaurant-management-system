package com.Restaurant.online_Restaurant.Dao;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Restaurant.online_Restaurant.Model.cart;

@Repository
public interface CartRepo extends JpaRepository<cart,Long> {

	Optional<cart> findByUserId(Long userId);

	

	

}
