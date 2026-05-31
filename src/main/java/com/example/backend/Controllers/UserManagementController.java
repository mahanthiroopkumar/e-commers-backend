package com.example.backend.Controllers;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.Entites.Authorities;
import com.example.backend.Entites.Personaldetails;
import com.example.backend.Entites.Products;
import com.example.backend.Entites.Users;
import com.example.backend.Service.AuthoritiesService;
import com.example.backend.Service.PersonaldetailsService;
import com.example.backend.Service.SignupService;

@RestController
public class UserManagementController {
   
	@GetMapping("/showMyLoginPage")
	public ResponseEntity<Map<String, Object>> showMyLoginPage(){
		return ResponseEntity
				.status(HttpStatus.UNAUTHORIZED)
				.body(Map.of("message","not authenticated please login"));
	}
	
	@Autowired
	private SignupService signupService;
	
	@Autowired
	private AuthoritiesService authoritiesService;
	
	@PostMapping("/saveSignupDetails")
	public ResponseEntity<Map<String, Object>> saveSignupDetails(@RequestBody Users users) {
		Users userbyname=signupService.findByUsername(users.getUsername());
		if(userbyname!=null) {
			return ResponseEntity
					.status(HttpStatus.CONFLICT)
					.body(Map.of("message","user already exists"));
		}
		signupService.save(users);
		Authorities authorities=new Authorities();
		authorities.setUsername(users.getUsername());
		authorities.setAuthority("ROLE_USER");
		authoritiesService.save(authorities);
	    return ResponseEntity
	        .status(HttpStatus.CREATED)
	        .body(Map.of("message", "User registered successfully"));
	}
    
	@GetMapping("/dashboardDetails")
	public ResponseEntity<Map<String,Object>> dashboardDetails(Principal principal){
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(Map.of("username",principal.getName()));
	}
	
	@GetMapping("/")
	public ResponseEntity<Map<String,Object>> homePage(){
		Map<String,Object> result=new HashMap<>();
		result.put("message","login successfull");
		result.put("role","USER");
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(result);
	}
	
	@GetMapping("/admin/home")
	public ResponseEntity<Map<String,Object>> adminHome(){
		Map<String,Object> result=new HashMap<>();
		result.put("message","your successfully logged in as ADMIN");
		result.put("role","ADMIN");
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(result);
	}
	
	@GetMapping("/access_denied")
	public ResponseEntity<Map<String,Object>> accessDenied(){
		return ResponseEntity
				.status(HttpStatus.FORBIDDEN)
				.body(Map.of("message","You don't have permission to access this resource."));
	}
	
	@GetMapping("/admin/usersDetails")
	public ResponseEntity<Map<String,Object>> usersDetails(){
		List<Authorities> all = authoritiesService.findAll();
		return ResponseEntity
			 .status(HttpStatus.OK)
			 .body(Map.of("allUsers",all));
	}
	
	@Autowired
	private PersonaldetailsService personaldetailsService;
	
	@GetMapping("/personalDetails")
	public ResponseEntity<Map<String,Object>> personalDetails(Principal principal){
		List<Personaldetails> byUsername = personaldetailsService.findByUsername(principal.getName());
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(Map.of("details",byUsername));
	}
	
}
