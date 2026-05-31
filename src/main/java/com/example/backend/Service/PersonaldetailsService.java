package com.example.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.Entites.Personaldetails;
import com.example.backend.Repositories.PersonaldetailsRepository;

@Service
public class PersonaldetailsService {
    
	@Autowired
	private PersonaldetailsRepository personaldetailsRepository;
	
	public List<Personaldetails> findByUsername(String username) {
		return personaldetailsRepository.findByUsername(username);
	}
	
	public void save(Personaldetails personaldetails) {
		personaldetailsRepository.save(personaldetails);
	}
}
