package com.Restaurant.online_Restaurant.Dao;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.Otp;

public interface OtpRepository extends JpaRepository<Otp,Long>{

	Optional<Otp> findTopByPhoneOrderByCreatedAtDesc(String phone);

}
