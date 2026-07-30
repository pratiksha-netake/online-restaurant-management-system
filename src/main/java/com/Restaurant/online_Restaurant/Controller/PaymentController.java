package com.Restaurant.online_Restaurant.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.Payment;
import com.Restaurant.online_Restaurant.Service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {
	
	@Autowired
	public PaymentService paymentService;
    
	
	@PostMapping("/create")
	public Payment createPayment(
			@RequestParam Long orderId,
			@RequestParam Long userId,
			@RequestParam Double amount,
			@RequestParam String method
			){
		return paymentService.createPayment(orderId,userId,amount,method);
	}
	
	@PostMapping("/complete/{paymentId}")
	public Payment completePayment(
			@PathVariable Long paymentId,
			@RequestParam boolean success
			){
		
		return  paymentService.completePayment(paymentId,success);
		
	}
	
	
	@GetMapping
	public List<Payment> getAllPayments(){

	    return paymentService.getAllPayments();

	}
}
