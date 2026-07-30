package com.Restaurant.online_Restaurant.Service;




import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.Restaurant.online_Restaurant.Dao.UserRepository;



@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String phone)
            throws UsernameNotFoundException {

        com.Restaurant.online_Restaurant.Model.User user =
                userRepository.findByPhone(phone)
                        .orElseThrow(() ->
                                new UsernameNotFoundException("User not found"));
        
        
        System.out.println("PHONE : " + user.getPhone());
        System.out.println("ROLE : " + user.getRole());
        return new User(
                user.getPhone(),
                "",
                List.of(
                        new SimpleGrantedAuthority("ROLE_" + user.getRole())
                )
        );
    }
}