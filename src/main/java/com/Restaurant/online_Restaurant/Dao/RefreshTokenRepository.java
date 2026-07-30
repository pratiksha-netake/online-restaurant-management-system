package com.Restaurant.online_Restaurant.Dao;


import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Restaurant.online_Restaurant.Model.RefreshToken;

public interface RefreshTokenRepository extends JpaRepository<RefreshToken,Long>{

	Optional<RefreshToken> findByToken(String token);

	void deleteByToken(String token);

}

