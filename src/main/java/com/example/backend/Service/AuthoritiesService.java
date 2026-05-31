package com.example.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.Entites.Authorities;
import com.example.backend.Repositories.AuthoritiesRepository;

@Service
public class AuthoritiesService {

	@Autowired
	private AuthoritiesRepository authoritiesRepository;
	
	public void save(Authorities authorities) {
		authoritiesRepository.save(authorities);
	}
	
	public  List<Authorities> findAll() {
		return authoritiesRepository.findAll();
	}
}
