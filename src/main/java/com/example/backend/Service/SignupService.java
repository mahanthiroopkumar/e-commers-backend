package com.example.backend.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.example.backend.Entites.Users;
import com.example.backend.Repositories.UserRepository;

@Service
public class SignupService {
     
	@Autowired
	private UserRepository userRepository;
	
	@Autowired
	private PasswordEncoder passwordEncoder;
	
	public void save(Users users) {
		String encodedPassword=passwordEncoder.encode(users.getPassword());
		users.setPassword(encodedPassword);
		userRepository.save(users);
	}
	
	public Users findByUsername(String username) {
		return userRepository.findByUsername(username);
	}
}
