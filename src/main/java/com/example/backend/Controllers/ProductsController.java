package com.example.backend.Controllers;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.example.backend.Entites.Authorities;
import com.example.backend.Entites.Products;
import com.example.backend.Repositories.AuthoritiesRepository;
import com.example.backend.Service.AuthoritiesService;
import com.example.backend.Service.ProductsService;

@RestController
public class ProductsController {
	
	@Autowired
	private ProductsService productsService;
	
	@GetMapping("/admin/home/{pagenumber}")
	public ResponseEntity<Map<String,Object>> adminHome(@PathVariable("pagenumber") int page){
		Map<String,Object> result=new HashMap<>();
		Page<Products> list = productsService.findAll(page);
		for(Products product:list) {
			product.setImagepath("/product/"+product.getProductid()+"/image");
		}
		result.put("message","your successfully logged in as ADMIN");
		result.put("role","ADMIN");
		result.put("products",list.getContent());
		result.put("First", list.isFirst());
		result.put("Last", list.isLast());
		return ResponseEntity
				.status(HttpStatus.OK)
				.body(result);
	}
	
   @PostMapping("/admin/saveProducts")
   public ResponseEntity<Map<String,Object>> saveProducts(@RequestPart("imagetype") MultipartFile image
		   ,@RequestPart("product") Products products){
	   try {
		   products.setImage(image.getBytes());	
		   products.setImagetype(image.getContentType());
		   productsService.save(products);
	   }catch(Exception e) {
		   return ResponseEntity
				   .status(HttpStatus.CONFLICT)
				   .body(Map.of("message","Product no Added :="+e));
	   }
	   return ResponseEntity
			   .status(HttpStatus.CREATED)
			   .body(Map.of("message"," Product Added Succussfully"));
   }
   
   @GetMapping("/admin/updateProduct/{id}")
   public ResponseEntity<Map<String,Object>> updateProduct(@PathVariable("id") int productid){
	   Products byId = productsService.findById(productid);
	   return ResponseEntity
			   .status(HttpStatus.OK)
			   .body(Map.of("product",byId));
   }
   
   @DeleteMapping("/admin/deleteProduct/{id}")
   public ResponseEntity<Map<String,Object>> deleteProduct(@PathVariable("id") int productid){
	   productsService.deleteById(productid);
	   return ResponseEntity
			   .status(HttpStatus.OK)
			   .body(Map.of("message","Product Deleted Succussdully"));
   }
   
   @GetMapping("/findAllProducts/{pagenumber}")
   public ResponseEntity<Map<String,Object>> findAllProducts(Principal principal, @PathVariable("pagenumber") int page){
	   Map<String,Object> result=new HashMap<>();
	   Page<Products> list = productsService.findAll(page);
	   for(Products product:list) {
		   product.setImagepath("/product/"+product.getProductid()+"/image");
	   }
	   result.put("products",list.getContent());
	   result.put("First", list.isFirst());
	   result.put("Last", list.isLast());
	   if(principal!=null) {
		   result.put("flag",true);
	   }
	   else {
		   result.put("flag",false);
	   }
	   return ResponseEntity
			   .status(HttpStatus.OK)
			   .body(result);
   }
   
   @GetMapping("/product/{productid}/image")
   public ResponseEntity<byte[]> getProductImage(@PathVariable("productid") int productid){
	   Products byId = productsService.findById(productid);
	   return ResponseEntity
	   .status(HttpStatus.OK)
	   .contentType(MediaType.parseMediaType(byId.getImagetype()))
	   .body(byId.getImage());
   }
   
   
}