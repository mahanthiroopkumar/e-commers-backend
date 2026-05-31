package com.example.backend.Controllers;

import java.security.Principal;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.backend.Entites.Cart;
import com.example.backend.Entites.Products;
import com.example.backend.Service.CartService;

@RestController
public class CartController {
   
	@Autowired
	private CartService cartService;
	
	@PostMapping("/addToCart")
	public ResponseEntity<Map<String,Object>> addTocart(@RequestBody Products product,Principal principal){
		Optional<Cart> byProducts = cartService.findByProductsAndUsername(product,principal.getName());
		if(byProducts.isEmpty()) {
			Cart cart=new Cart();
			cart.setProducts(product);
			cart.setUsername(principal.getName());
			cart.setQuantity(1);
			cartService.addToCart(cart);
		}
		else if(byProducts.get().getQuantity()>byProducts.get().getProducts().getQuantity()-1) {
			return ResponseEntity
					.status(HttpStatus.CONFLICT)
					.body(Map.of("message","insufficent products,You already added maximum quantity of the product")); 
		}
		else {
		  Cart cart=byProducts.get();
		  cart.setQuantity(cart.getQuantity()+1);
		  cartService.addToCart(cart);
		}
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(Map.of("message","product added to Cart"));
	}
	
	@GetMapping("/cartProducts")
	public ResponseEntity<Map<String,Object>> cartProducts(Principal principal){
		List<Cart> cartProducts = cartService.cartProducts(principal.getName());

		for(Cart cart:cartProducts) {
			cart.getProducts().setImagepath("/product/"+cart.getProducts().getProductid()+"/image");
		}
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(Map.of("products",cartProducts));
	}
	
	@DeleteMapping("/removeItem/{cartid}")
	public ResponseEntity<Map<String,Object>> removeItem(@PathVariable("cartid") int cartId){
		cartService.deleteById(cartId);
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(Map.of("message","item removed from cart"));
	}
}
