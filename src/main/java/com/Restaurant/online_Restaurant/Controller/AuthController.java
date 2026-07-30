package com.Restaurant.online_Restaurant.Controller;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.Restaurant.online_Restaurant.Model.RefreshToken;
import com.Restaurant.online_Restaurant.Model.Response;
import com.Restaurant.online_Restaurant.Model.User;
import com.Restaurant.online_Restaurant.Security.JwtUtil;
import com.Restaurant.online_Restaurant.Service.OtpService;
import com.Restaurant.online_Restaurant.Service.RefreshTokenService;
import com.Restaurant.online_Restaurant.Service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {
    
    @Autowired
    private OtpService otpService;

    @Autowired
    private UserService userService;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/send-otp")
    public String sendOtp(@RequestParam String phone) {
        otpService.sendOtp(phone);
        return "OTP sent successfully";
    }

    @PostMapping("/verify-otp")
    public ResponseEntity<Response> verifyOtp(
            @RequestParam String phone,
            @RequestParam String otp) {
    	
    	System.out.println("VERIFY OTP CALLED");

        boolean isValid = otpService.verifyOtp(phone, otp);

        if (!isValid) {
            return ResponseEntity
                    .badRequest()
                    .body(new Response("Otp expired", otp, otp,null,null));
        }

        User user = userService.findOrCreateUser(phone);

        String token = jwtUtil.generateToken(user.getPhone(), user.getRole());

        RefreshToken refreshToken =
                refreshTokenService.createRefreshToken(user.getPhone());

        return ResponseEntity.ok(

        	    new Response(
        	        "Login Successful",
        	        token,
        	        refreshToken.getToken(),
        	        user.getRole(),
        	        user.getId()
        	    )

        	);
    }
    

    @PostMapping("/refresh")
    public ResponseEntity<Response> refreshToken(@RequestParam String refreshToken) {

        RefreshToken token = refreshTokenService.verifyToken(refreshToken);


        User user = userService.findByPhone(token.getPhone());
        
        String accessToken =
                jwtUtil.generateToken(user.getPhone(), user.getRole());

        return ResponseEntity.ok(
                new Response("Token refreshed", accessToken, refreshToken,user.getRole(),user.getId())
        );
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logout(@RequestParam String refreshToken) {

        refreshTokenService.deleteByToken(refreshToken);

        return ResponseEntity.ok("Logged out Successfully");
    }
}