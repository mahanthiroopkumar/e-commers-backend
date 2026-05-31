package com.example.backend.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import com.example.backend.Entites.Products;
import com.example.backend.Repositories.ProductsRepository;

@Service
public class ProductsService {
   
	@Autowired
	private ProductsRepository productsRepository;
	
	public Page<Products> findAll(int pagemunber) {
		return productsRepository.findAll(PageRequest.of(pagemunber, 3));
	}
	
	public void save(Products products) {
		productsRepository.save(products);
	}
	
	public Products findById(int id) {
		return productsRepository.findById(id).get();
	}
	
	public void deleteById(int id) {
		productsRepository.deleteById(id);
	}
}
