package com.Restaurant.online_Restaurant.Model;

import java.time.LocalTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name="restaurants")
public class Restaurant {
			
		@Id
		@GeneratedValue(strategy=GenerationType.IDENTITY)
		private Long id;
		
		private String name;
		
		private String description;
		
		private String address;
		
		private String phone;
		
		private String cuisine;
		
		private Double deliveryFee;
		
		private Integer deliveryTime;
		
		private String imageUrl;
		
		private LocalTime openingTime;
		
		private LocalTime closingTime;
		
		private Double latitude;
		
		private Double longitude;
		
		private boolean open;
		
		private String status;

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}
		
		public Double getLatitude() {
		    return latitude;
		}

		public void setLatitude(Double latitude) {
		    this.latitude = latitude;
		}

		public Double getLongitude() {
		    return longitude;
		}

		public void setLongitude(Double longitude) {
		    this.longitude = longitude;
		}

		public String getDescription() {
			return description;
		}

		public void setDescription(String description) {
			this.description = description;
		}

		public String getAddress() {
			return address;
		}

		public void setAddress(String address) {
			this.address = address;
		}

		public String getPhone() {
			return phone;
		}

		public void setPhone(String phone) {
			this.phone = phone;
		}

		public String getCuisine() {
			return cuisine;
		}

		public void setCuisine(String cuisine) {
			this.cuisine = cuisine;
		}

		public Double getDeliveryFee() {
			return deliveryFee;
		}

		public void setDeliveryFee(Double deliveryFee) {
			this.deliveryFee = deliveryFee;
		}

		public Integer getDeliveryTime() {
			return deliveryTime;
		}

		public void setDeliveryTime(Integer deliveryTime) {
			this.deliveryTime = deliveryTime;
		}

		public String getImageUrl() {
			return imageUrl;
		}

		public void setImageUrl(String imageUrl) {
			this.imageUrl = imageUrl;
		}

		public LocalTime getOpeningTime() {
			return openingTime;
		}

		public void setOpeningTime(LocalTime openingTime) {
			this.openingTime = openingTime;
		}
		

		public LocalTime getClosingTime() {
			return closingTime;
		}

		public void setClosingTime(LocalTime closingTime) {
			this.closingTime = closingTime;
		}

		public boolean isOpen() {
			return open;
		}

		public void setOpen(boolean open) {
			this.open = open;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}
		
		

	}
