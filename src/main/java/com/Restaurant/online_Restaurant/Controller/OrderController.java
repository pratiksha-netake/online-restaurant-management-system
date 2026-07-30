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
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.Order;
import com.Restaurant.online_Restaurant.Model.OrderStatus;
import com.Restaurant.online_Restaurant.Service.OrderService;

@RestController
@RequestMapping("/orders")
public class OrderController {
	
	@Autowired
	private OrderService orderService;
	
	
	@PostMapping("/place/{userId}")
	public ResponseEntity<Order> placeOrder(
			@PathVariable Long userId,
			@RequestParam String deliveryAddress
			){
		
		
		Order order = orderService.placeOrder(userId,deliveryAddress);
		
		return new ResponseEntity<>( order,HttpStatus.CREATED);		
	}
	
	
	@GetMapping
	public ResponseEntity<List<Order>> getAllOrders(){

	    return ResponseEntity.ok(
	            orderService.getAllOrders());

	}
	
	@GetMapping("/{orderId}")
	public ResponseEntity<Order> getOrderById(
			@PathVariable Long orderId
			){
		
		return ResponseEntity.ok(orderService.getOrderById(orderId));
	}
	
	
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<Order>> getOrdersByUser(
			@PathVariable Long userId
			){
		
		return ResponseEntity.ok(orderService.getOrdersByUser(userId));
	}

	
	@PatchMapping("/{orderId}/status")
	public ResponseEntity<Order> updateOrderStatus(
			
			@PathVariable Long orderId,
			@RequestParam OrderStatus status
			
			){
		
		return ResponseEntity.ok(orderService.updateOrderStatus(orderId,status));
	}
	
	
	
	@DeleteMapping("/{orderId}")
	public ResponseEntity<String> cancelOrder(@PathVariable Long orderId){
		orderService.cancelOrder(orderId);
		
		return ResponseEntity.ok("Order cancelled successfully");
		
		
	}
	
	
}
