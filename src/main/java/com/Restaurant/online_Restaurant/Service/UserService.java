package com.Restaurant.online_Restaurant.Service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.UserRepository;
import com.Restaurant.online_Restaurant.Model.User;



@Service
public class UserService {
	
	@Autowired
	private UserRepository userRepository;
	
	
	public User findOrCreateUser(String phone) {
	
		
				
					User user = userRepository.findByPhone(phone)
							.orElse(null);
					
					if(user==null) {
						user=new User();
						user.setPhone(phone);
						user.setRole("CUSTOMER");
						userRepository.save(user);
					}
					
				
					return user;
	}

	public User findByPhone(String phone){

    return userRepository
            .findByPhone(phone)
            .orElseThrow(() ->
                    new RuntimeException("User not found"));

}

}
