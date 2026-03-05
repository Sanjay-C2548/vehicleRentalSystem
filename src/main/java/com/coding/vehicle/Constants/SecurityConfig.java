//package com.coding.vehicle.Constants;
//
//import org.springframework.context.annotation.Configuration;
//import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
//import org.springframework.security.config.annotation.web.builders.HttpSecurity;
//import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
//import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
//import org.springframework.security.config.http.SessionCreationPolicy;
//@Configuration
//@EnableWebSecurity
//public class SecurityConfig extends WebSecurityConfigurerAdapter {
//
//    @Override
//    protected void configure(HttpSecurity http) throws Exception {
////        http.sessionManagement().sessionCreationPolicy(SessionCreationPolicy.ALWAYS)
////                .and().authorizeRequests().anyRequest().authenticated();
////        http.authorizeRequests().antMatchers("/").permitAll().anyRequest().authenticated()
////                .and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.ALWAYS);
//        http
//                .csrf().disable()  // Disable CSRF for testing
//                .authorizeRequests()
//                .anyRequest().permitAll().and().sessionManagement().sessionCreationPolicy(SessionCreationPolicy.ALWAYS);
//    }
//}
