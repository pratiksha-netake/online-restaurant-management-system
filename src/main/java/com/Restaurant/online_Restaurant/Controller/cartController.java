package com.Restaurant.online_Restaurant.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.Cartitem;
import com.Restaurant.online_Restaurant.Model.cart;
import com.Restaurant.online_Restaurant.Service.CartService;

@RestController
@RequestMapping("/cart")
public class cartController {
	
	
	@Autowired
	private CartService cartService;
	
	
	@PostMapping("/{userId}/add")
	public ResponseEntity<cart> addItemToCart(
			@PathVariable Long userId,
			@RequestBody Cartitem cartitem
			){
	
	
	return new ResponseEntity<>(
			cartService.addItemToCart(userId,cartitem),HttpStatus.CREATED);

	}
	
	
	@GetMapping("/{userId}")
	public ResponseEntity<cart> getCard(
			@PathVariable Long userId
			){
	
	return ResponseEntity.ok(cartService.getCartByUser(userId));
}
	
	@PutMapping("/{userId}/item/{cartItemId}")
	public ResponseEntity<cart> updateCartItem(
			@PathVariable Long userId,
			@PathVariable Long cartItemId,
			@RequestParam Integer quantity
			){
		return ResponseEntity.ok(cartService.updateCartItem(
				userId,
				cartItemId,
				quantity
				));
	}
	
	@DeleteMapping("/{userId}/item/{cartItemId}")
	public ResponseEntity<cart> removeCartItem
	(
			@PathVariable Long userId,
			@PathVariable Long cartItemId){
		
		return ResponseEntity.ok(cartService.removeCartItem(
				userId,
				cartItemId
				));
	}
	
	
	@DeleteMapping("/{userId}/clear")
	public ResponseEntity<String> clearCart(
			@PathVariable Long userId
			){
		
		cartService.clearCart(userId);
		
		return ResponseEntity.ok("Cart cleared successfully");
		
	}
}
