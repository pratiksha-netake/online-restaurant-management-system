package com.Restaurant.online_Restaurant.Service;

import java.util.ArrayList;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.CartRepo;
import com.Restaurant.online_Restaurant.Model.Cartitem;
import com.Restaurant.online_Restaurant.Model.cart;

@Service
public class CartService {
	
	@Autowired
	private CartRepo cartrepo;

	public cart addItemToCart(Long userId, Cartitem cartitem) {

	    Optional<cart> optionalCart = cartrepo.findByUserId(userId);

	    cart cart;

	    if (optionalCart.isPresent()) {
	        cart = optionalCart.get();
	    } else {
	        cart = new cart();
	        cart.setUserId(userId);
	        cart.setCartItems(new ArrayList<>());
	        cart.setTotalAmount(0.0);
	    }

	    if (cart.getCartItems() == null) {
	        cart.setCartItems(new ArrayList<>());
	    }

	    // Check if item already exists
	    boolean found = false;

	    for (Cartitem item : cart.getCartItems()) {

	        if (item.getMenuItemId().equals(cartitem.getMenuItemId())) {

	            item.setQuantity(item.getQuantity() + cartitem.getQuantity());

	            found = true;

	            break;
	        }
	    }

	    // New item
	    if (!found) {

	        cart.getCartItems().add(cartitem);

	    }

	    calculateTotal(cart);

	    return cartrepo.save(cart);
	}
	

	private void calculateTotal(cart cart) {
		double total =  0;
		
		for(Cartitem item : cart.getCartItems()) {
			
			if(item.getPrice()!=null && item.getQuantity()!=null) {
				
				total += item.getPrice() * item.getQuantity();
			}
		}
		
		cart.setTotalAmount(total);
	}



	public cart getCartByUser(Long userId) {
		// TODO Auto-generated method stub
		return cartrepo.findByUserId(userId)
				.orElseThrow(()->
				new RuntimeException("cart not found")
				);
	}



	public cart updateCartItem(Long userId, Long cartItemId, Integer quantity) {
		cart cart = getCartByUser(userId);
		cart.getCartItems().forEach(item ->{
			if(item.getId().equals(cartItemId))
				item.setQuantity(quantity);
			
		});
		
		calculateTotal(cart);
		
		return cartrepo.save(cart);
	}
	
	
	

	public cart removeCartItem(
	        Long userId,
	        Long cartItemId) {

	   cart cart =
	            cartrepo.findByUserId(userId)
	            .orElseThrow(()->
	            	new RuntimeException("cart not found"));
	            

	    cart.getCartItems().removeIf(
	            item -> item.getId()
	                    .equals(cartItemId)
	    );

	    calculateTotal(cart);

	    return cartrepo.save(cart);
	}

	

	public void clearCart(Long userId) {
		cart cart=getCartByUser(userId);
			cart.getCartItems().clear();
			cart.setTotalAmount(0.0);
			cartrepo.save(cart);
			
		}
		
	}
	
	

	

	

