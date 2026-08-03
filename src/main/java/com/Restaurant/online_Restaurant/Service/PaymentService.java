package com.Restaurant.online_Restaurant.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.OrderRepo;
import com.Restaurant.online_Restaurant.Dao.PaymentRepo;
import com.Restaurant.online_Restaurant.Model.Order;
import com.Restaurant.online_Restaurant.Model.OrderStatus;
import com.Restaurant.online_Restaurant.Model.Payment;
import com.Restaurant.online_Restaurant.Model.PaymentStatus;


@Service
public class PaymentService {
	
	@Autowired
	private OrderRepo orderRepo;
	
	@Autowired
	private PaymentRepo paymentRepo;

	public Payment createPayment(
	        Long orderId,
	        Long userId,
	        Double amount,
	        String method) {


	    Order order =
	            orderRepo.findById(orderId)
	            .orElseThrow(() ->
	            new RuntimeException("Order not found"));

	    if(order.getStatus() == OrderStatus.DELIVERED) {
	        throw new RuntimeException("Order is already delivered.");
	    }

	    if(order.getStatus()!=OrderStatus.CONFIRMED){

	        throw new RuntimeException(
	        "Restaurant has not accepted the order yet");

	    }



	    Payment payment = new Payment();


	    payment.setOrderId(orderId);

	    payment.setUserId(userId);

	    payment.setAmount(amount);

	    payment.setPaymentMethod(method);

	    payment.setStatus(PaymentStatus.PENDING);

	    payment.setPaymentTime(LocalDateTime.now());


	    return paymentRepo.save(payment);

	}

	public Payment completePayment(Long paymentId, boolean success) {
		// TODO Auto-generated method stub
		
		Payment payment = paymentRepo.findById(paymentId)
				.orElseThrow(()-> new RuntimeException("Payment not found"));
		
		if(success) {
			payment.setStatus(PaymentStatus.SUCCESS);
		}else {
			payment.setStatus(PaymentStatus.FAILED);
		}
		
		payment.setPaymentTime(LocalDateTime.now());
		
		return  paymentRepo.save(payment);
	}
	
	
	public List<Payment> getAllPayments(){

	    return paymentRepo.findAll();

	}

}
