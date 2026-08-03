package com.Restaurant.online_Restaurant.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import com.Restaurant.online_Restaurant.Security.JwtFilter;

@Configuration
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            JwtFilter jwtFilter) throws Exception {

        http
            .csrf(csrf -> csrf.disable())

            .headers(headers ->
                headers.frameOptions(frame -> frame.sameOrigin())
            )

            .authorizeHttpRequests(auth -> auth

                // =====================================
                // PUBLIC HTML PAGES
                // =====================================

                .requestMatchers(
                        "/",
                        "/index.html",

                        "/login.html",
                        "/verify-otp.html",

                        // USER HTML
                        "/user-home.html",
                        "/restaurants-list.html",
                        "/restaurant-details.html",
                        "/restaurant-menu.html",
                        "/shopping-cart.html",
                        "/checkout.html",
                        "/checkout-success.html",
                        "/order-success.html",
                        "/my-orders.html",
                        "/order-details.html",
                        "/add-review.html",
                        "/category-food.html",
                        
                        
                        "/user-payment.html",
                        "/payment-success.html",
                        "/payment-receipt.html",

                        // ADMIN HTML
                        "/dashboard.html",
                        "/restaurants.html",
                        "/menu-management.html",
                        "/orders.html",
                        "/payments.html",
                        "/reviews.html",

                        // Static files
                        "/css/**",
                        "/js/**",
                        "/images/**",
                        "/favicon.ico",

                        // Authentication
                        "/auth/**"

                ).permitAll()

                // =====================================
                // RESTAURANT API
                // =====================================

                .requestMatchers(
                        "/restaurants/getAllRestaurant",
                        "/restaurants/search",
                        "/restaurants/searchAll",
                        "/restaurants/location",
                        "/restaurants/cuisine",
                        "/restaurants/nearBy",
                        "/restaurants/*"
                ).hasAnyRole("ADMIN", "CUSTOMER")

                .requestMatchers(
                        "/restaurants/add",
                        "/restaurants/*/status"
                ).hasRole("ADMIN")

                // =====================================
                // MENU API
                // =====================================

                .requestMatchers(
                        "/menu/getAllMenuItems",
                        "/menu/categories",
                        "/menu/category/**",
                        "/menu/restaurant/**",
                        "/menu/*"
                ).hasAnyRole("ADMIN", "CUSTOMER")

                .requestMatchers("/menu/add")
                .hasRole("ADMIN")

                // =====================================
                // CART
                // =====================================

                .requestMatchers("/cart/**")
                .hasRole("CUSTOMER")

                // =====================================
                // ORDERS
                // =====================================

                .requestMatchers("/orders/user/**")
                .hasAnyRole("ADMIN", "CUSTOMER")

                .requestMatchers("/orders/place/**")
                .hasRole("CUSTOMER")

                .requestMatchers(
                        "/orders",
                        "/orders/*/status"
                )
                .hasRole("ADMIN")

                // =====================================
                // REVIEWS
                // =====================================

                .requestMatchers(
                        "/reviews",
                        "/reviews/restaurant/**"
                )
                .hasAnyRole("ADMIN", "CUSTOMER")

                // =====================================
                // PAYMENTS
                // =====================================

                .requestMatchers(
                        "/payments/create",
                        "/payments/complete/**"
                )
                .hasAnyRole("ADMIN", "CUSTOMER")

                .requestMatchers("/payments")
                .hasRole("ADMIN")

                // =====================================
                // EVERYTHING ELSE
                // =====================================

                .anyRequest().authenticated()

            )

            .addFilterBefore(
                    jwtFilter,
                    UsernamePasswordAuthenticationFilter.class
            );

        return http.build();
    }
}