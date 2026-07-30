package com.Restaurant.online_Restaurant.Service;



import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.OtpRepository;
import com.Restaurant.online_Restaurant.Model.Otp;


@Service
public class OtpService {
	
	
	@Autowired
	private OtpRepository otpRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	

	public void sendOtp(String phone) {
		
		
		Random r=new Random();
		String otp = String.valueOf(r.nextInt(900000)+100000);
		
		String hashOtp = passwordEncoder.encode(otp);
		
		Otp otpEntity=new Otp();
		
		otpEntity.setPhone(phone);
		otpEntity.setOtpHash(hashOtp);
		otpEntity.setExpiryTime(LocalDateTime.now().plusMinutes(5));
		
		otpRepository.save(otpEntity);
		
		System.out.println("OTP for"+ phone + "is :" + otp);		
		
	}
	
	public boolean verifyOtp(String phone,String otpInput) {
		Otp otp = otpRepository
				.findTopByPhoneOrderByCreatedAtDesc(phone)
				.orElseThrow(()->new RuntimeException("OTP not found"));
		
		if(otp.isUsed()) {
			throw new RuntimeException("otp already Used");
			
		}
		
		if(otp.getExpiryTime().isBefore(LocalDateTime.now())) {
			throw new RuntimeException("otp expired");
		}
		
		if(!passwordEncoder.matches(otpInput,otp.getOtpHash())) {
			throw new RuntimeException("invalid OTP");
		}
		
		otp.setUsed(true);
		otpRepository.save(otp);
		return true;
		
		
	}
	
	
	
	

}
