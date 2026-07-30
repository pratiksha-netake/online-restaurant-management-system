package com.Restaurant.online_Restaurant.Model;


public class Response {
	
	private String message;
	private String token;
	private String refreshToken;
    private Long userId;
	
	private String role;
	public Response(String message, String token,String refreshToken,String role,Long userId) {
		super();
		this.message = message;
		this.token = token;
		this.refreshToken=refreshToken;
		this.role=role;
		this.userId=userId;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public String getToken() {
		return token;
	}
	public void setToken(String token) {
		this.token = token;
	}
	
	public void setrefreshToken(String refreshToken) {
		this.refreshToken=refreshToken;
	}
	
	public String getrefreshToken() {
		return refreshToken;
	}
	
	 public String getRole(){
	        return role;
	    }
	 public Long getUserId() {
		return userId;
	 }
	 public void setUserId(Long userId) {
		this.userId = userId;
	 }
	

}
