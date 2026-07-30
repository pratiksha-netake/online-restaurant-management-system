package com.Restaurant.online_Restaurant.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.Payment;

public interface PaymentRepo extends JpaRepository<Payment,Long> {

}
