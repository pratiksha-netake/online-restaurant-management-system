package com.Restaurant.online_Restaurant.Model;



import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name="otp")
public class Otp {
	
	@Id
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable=false)
	private String phone;
	
	@Column(name="otp_hash",nullable=false)
	private String otpHash;
	
	@Column(name="expiry_time",nullable=false)
	private LocalDateTime expiryTime;
	
	@Column(name="is_used",nullable=false)
	private boolean isUsed=false;
	
	@Column(name="created_at",updatable=false)
	private LocalDateTime createdAt;
	
	
	@PrePersist
	public void onCreate() {
		this.createdAt=LocalDateTime.now();
	}


	public Long getId() {
		return id;
	}


	public void setId(Long id) {
		this.id = id;
	}


	public String getPhone() {
		return phone;
	}


	public void setPhone(String phone) {
		this.phone = phone;
	}


	public String getOtpHash() {
		return otpHash;
	}


	public void setOtpHash(String otpHash) {
		this.otpHash = otpHash;
	}


	public LocalDateTime getExpiryTime() {
		return expiryTime;
	}


	public void setExpiryTime(LocalDateTime expiryTime) {
		this.expiryTime = expiryTime;
	}


	public boolean isUsed() {
		return isUsed;
	}


	public void setUsed(boolean isUsed) {
		this.isUsed = isUsed;
	}


	public LocalDateTime getCreatedAt() {
		return createdAt;
	}


	public void setCreatedAt(LocalDateTime createdAt) {
		this.createdAt = createdAt;
	}

}
