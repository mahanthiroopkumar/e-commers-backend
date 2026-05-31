package com.example.backend.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.backend.Entites.Cart;
import com.example.backend.Entites.Products;
import com.example.backend.Repositories.CartRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
    
	@Autowired
	private CartRepository cartRepository;
	
	public void addToCart(Cart cart) {
		cartRepository.save(cart);
	}
	
	public List<Cart> cartProducts(String username) {
		return cartRepository.findByUsername(username);
	}
	
	public  Optional<Cart> findByProductsAndUsername(Products products,String username) {
		return cartRepository.findByProductsAndUsername(products, username);
	}
	
	public void deleteById(int cartId){
		cartRepository.deleteById(cartId);
	}
	
	public List<Cart> findByUsername(String username) {
		return cartRepository.findByUsername(username);
	}
	
	@Transactional
	public void deleteAllByUsername(String username) {
		cartRepository.deleteAllByUsername(username);
	}
}
