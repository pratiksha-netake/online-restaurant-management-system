package com.Restaurant.online_Restaurant.Service;


import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.RefreshTokenRepository;
import com.Restaurant.online_Restaurant.Model.RefreshToken;


@Service
public class RefreshTokenService {
	
	
	@Autowired 
	private RefreshTokenRepository repository;
	
	
	public RefreshToken  createRefreshToken(String phone) {
		
		RefreshToken token=new RefreshToken();
		token.setPhone(phone);
		token.setToken(UUID.randomUUID().toString());
		token.setExpirydate(LocalDateTime.now().plusDays(7));
		
		return repository.save(token);
		
	}
	
	
	public RefreshToken verifyToken(String token) {
		RefreshToken refreshToken =repository.findByToken(token)
				.orElseThrow(()->
					new RuntimeException("Invalid Refresh Token"));
		
		
		if(refreshToken.getExpirydate().isBefore(LocalDateTime.now())) {
			throw new RuntimeException("Refresh token expired");
		}
		
		return refreshToken;
	}
	
	
	
	public void deleteByToken(String token) {
		if(token==null || token.isEmpty()) {
			throw new RuntimeException("Refresh token is required");
		}
		
		
		repository.deleteByToken(token);
	}

}
