package com.example.backend.Controllers;

import java.security.Principal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.backend.BackendApplication;
import com.example.backend.Entites.Cart;
import com.example.backend.Entites.Ordereditems;
import com.example.backend.Entites.Orders;
import com.example.backend.Entites.Personaldetails;
import com.example.backend.Service.CartService;
import com.example.backend.Service.OrderService;
import com.example.backend.Service.PersonaldetailsService;

@RestController
public class OrdersController {
	
	@Autowired
	private CartService cartService;
	
	@Autowired
	private OrderService orderService;
    
	@Autowired
	private PersonaldetailsService personaldetailsService;
	
    @PostMapping("/placeOrder/{address}")
    public ResponseEntity<Map<String,Object>> placeOrder(@RequestBody Personaldetails personaldetails,@PathVariable("address") String address,Principal principal){
    	if(personaldetails.getFullname()!=null) {
    		personaldetails.setUsername(principal.getName());
        	personaldetailsService.save(personaldetails);
        	address=personaldetails.getFullname()+" "+personaldetails.getStreet()+" "+personaldetails.getTown()+" "+personaldetails.getState()+" "+personaldetails.getCountry()+"-"+personaldetails.getPincode();
    	}
    	List<Cart> byUsername = cartService.findByUsername(principal.getName());
    	if (byUsername.isEmpty()) {
    		return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(Map.of("message", "Cannot place order: Cart is empty."));
    	}
//        if("NAN".equals(address)) {
//        	System.out.println(address);
//        }
    	Orders placedOrder = orderService.placingOrder(principal.getName(), byUsername,address);
    	cartService.deleteAllByUsername(principal.getName());
    	Map<String,Object> result=new HashMap<>(); 
    	result.put("placedorder",placedOrder);
    	for(Cart cart:byUsername) {
			cart.getProducts().setImagepath("/product/"+cart.getProducts().getProductid()+"/image");
		}
    	result.put("cart",byUsername);
    	return ResponseEntity
    			.status(HttpStatus.CREATED)
    			.body(Map.of("order",result));
    }
    
    @GetMapping("/orders/{pagenumber}")
    public ResponseEntity<Map<String,Object>> orders(Principal principal,@PathVariable("pagenumber") int page){
    	Page<Orders> placedOrders = orderService.placedOrders(principal.getName(),page);
    	for(Orders order:placedOrders) {
    		for(Ordereditems ordereditem :order.getOrderedItems()) {
    			ordereditem.getProducts().setImagepath("/product/"+ordereditem.getProducts().getProductid()+"/image");
    		}
    	}
    	Map<String,Object> orders=new HashMap<>();
    	orders.put("placedorders", placedOrders.getContent());
    	orders.put("First",placedOrders.isFirst());
    	orders.put("Last", placedOrders.isLast());
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(orders);
    }
    
    @GetMapping("/admin/placedOrdersByAllUsers/{pagenumber}")
    public ResponseEntity<Map<String,Object>> placedOrdersByAllUsers(@PathVariable("pagenumber") int page){
    	Page<Orders> allOrders = orderService.allOrders(page);
    	for(Orders order:allOrders) {
    		for(Ordereditems ordereditem :order.getOrderedItems()) {
    			ordereditem.getProducts().setImagepath("/product/"+ordereditem.getProducts().getProductid()+"/image");
    		}
    	}
    	Map<String,Object> allorders=new HashMap<>();
    	allorders.put("allorders", allOrders.getContent());
    	allorders.put("First", allOrders.isFirst());
    	allorders.put("Last", allOrders.isLast());
    	return ResponseEntity
    			.status(HttpStatus.OK)
    			.body(allorders);
    }
}
