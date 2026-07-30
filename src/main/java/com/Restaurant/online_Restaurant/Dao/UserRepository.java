package com.Restaurant.online_Restaurant.Dao;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.User;


public interface UserRepository extends JpaRepository<User,Long>{

	Optional<User> findByPhone(String phone);

}
