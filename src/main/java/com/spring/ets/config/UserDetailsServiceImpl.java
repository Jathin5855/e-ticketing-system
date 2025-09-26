package com.spring.ets.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.spring.ets.entity.Login;
import com.spring.ets.service.ETSService;

@Service
public class UserDetailsServiceImpl implements UserDetailsService{

	@Autowired
	private ETSService etsservice;
	
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Login login = etsservice.getLoginDetails(username);
		
		if(login!=null)
		{
			System.out.println("User logged in as "+login.getRole());
			return new CustomUserDetails(login);
			
		}
		throw new UsernameNotFoundException("User Unavailable");
	}

}
