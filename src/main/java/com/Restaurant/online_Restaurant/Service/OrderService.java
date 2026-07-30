package com.Restaurant.online_Restaurant.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.CartRepo;
import com.Restaurant.online_Restaurant.Dao.OrderRepo;
import com.Restaurant.online_Restaurant.Model.Cartitem;
import com.Restaurant.online_Restaurant.Model.Order;
import com.Restaurant.online_Restaurant.Model.OrderItem;
import com.Restaurant.online_Restaurant.Model.OrderStatus;
import com.Restaurant.online_Restaurant.Model.cart;


@Service
public class OrderService {
	
	@Autowired 
	private  CartRepo  cartRepo;
	
	@Autowired
	private OrderRepo orderRepo;
	
	

	public Order placeOrder(Long userId, String deliveryAddress) {

	    cart cart = cartRepo.findByUserId(userId)
	            .orElseThrow(() ->
	            new RuntimeException("Cart not found"));

	    if(cart.getCartItems().isEmpty()) {
	        throw new RuntimeException("Cart is empty");
	    }


	    Order order = new Order();

	    order.setUserId(userId);

	    order.setRestaurantId(cart.getRestaurantId());

	    order.setDeliveryAddress(deliveryAddress);

	    order.setStatus(OrderStatus.PENDING);

	    order.setCreatedAt(LocalDateTime.now());

	    order.setTotalAmount(cart.getTotalAmount());



	    List<OrderItem> orderItems = new ArrayList<>();


	    for(Cartitem cartitem : cart.getCartItems()) {


	        OrderItem orderItem = new OrderItem();


	        orderItem.setMenuItemId(cartitem.getMenuItemId());

	        orderItem.setItemName(cartitem.getItemName());

	        orderItem.setQuantity(cartitem.getQuantity());

	        orderItem.setPrice(cartitem.getPrice());


	        orderItems.add(orderItem);

	    }


	    order.setOrderItems(orderItems);


	    // ONLY CREATE ORDER
	    // DO NOT CLEAR CART HERE


	    return orderRepo.save(order);

	}



	public Order getOrderById(Long orderId) {
		// TODO Auto-generated method stub
		return orderRepo.findById(orderId)
				.orElseThrow(()-> new RuntimeException("Order not found"));
	}



	public List<Order> getOrdersByUser(Long userId) {
		// TODO Auto-generated method stub
		return orderRepo.findByUserId(userId);
	}



	public Order  updateOrderStatus(Long userId, OrderStatus status) {
		// TODO Auto-generated method stub
		Order order=orderRepo.findById(userId)
				.orElseThrow(()->new RuntimeException("Order not found"));
		
		order.setStatus(status);
		
		return orderRepo.save(order);
	}
	
	
	public List<Order> getAllOrders(){

	    return orderRepo.findAll();

	}
	

	public void cancelOrder(Long orderId) {
		// TODO Auto-generated method stub
		Order order = orderRepo.findById(orderId)
				.orElseThrow(()-> new RuntimeException("Order not found"));
		
		order.setStatus(OrderStatus.CANCELLED);
		
		orderRepo.save(order);
		
	}

}
