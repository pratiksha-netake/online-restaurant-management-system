package com.Restaurant.online_Restaurant.Model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;

@Entity
public class cart {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	
	private Long id;
	
	private Long restaurantId;
	
	private Long userId;
	
	private Double totalAmount;
	
	@OneToMany(
			cascade=CascadeType.ALL,
			orphanRemoval=true
			)
	@JoinColumn(name="cart_id")
	private List<Cartitem> cartItems;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Long getUserId() {
		return userId;
	}

	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	
	public Long getRestaurantId() {
	    return restaurantId;
	}

	public void setRestaurantId(Long restaurantId) {
	    this.restaurantId = restaurantId;
	}

	public Double getTotalAmount() {
		return totalAmount;
	}

	public void setTotalAmount(Double totalAmount) {
		this.totalAmount = totalAmount;
	}

	public List<Cartitem> getCartItems() {
		return cartItems;
	}

	public void setCartItems(List<Cartitem> cartItems) {
		this.cartItems = cartItems;
	}
	

}
