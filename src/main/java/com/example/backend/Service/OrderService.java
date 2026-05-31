package com.example.backend.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.backend.Entites.Cart;
import com.example.backend.Entites.Ordereditems;
import com.example.backend.Entites.Orders;
import com.example.backend.Repositories.OrdereditemsRepository;
import com.example.backend.Repositories.OrdersRepository;

@Service
public class OrderService {


    
	@Autowired
	private OrdersRepository ordersRepository;
	
	@Autowired
	private OrdereditemsRepository ordereditemsRepository;
	
	public  Orders placingOrder(String username,List<Cart> cartProducts,String address) {
		int totalPrice=0;
		for(Cart cart:cartProducts) {
			totalPrice=totalPrice+(cart.getProducts().getPrice()*cart.getQuantity());	
		}
		Orders order=new Orders();
		order.setUsername(username);
		order.setTotalamount(totalPrice);
		order.setOrderdate(LocalDate.now());
		order.setStatus("PENDING");
		order.setAddress(address);
		ordersRepository.save(order);
		
		for(Cart cart:cartProducts) {
			Ordereditems ordereditems=new Ordereditems();
			ordereditems.setOrders(order);
			ordereditems.setProducts(cart.getProducts());
			ordereditems.setQuantity(cart.getQuantity());
			ordereditemsRepository.save(ordereditems);
		}
		return order;
	}
	
	public  Page<Orders> placedOrders(String username,int pagenumber) {
		return ordersRepository.findByUsername(username,PageRequest.of(pagenumber, 2));
	}
	
	public Page<Orders> allOrders(int page) {
		return ordersRepository.findAll(PageRequest.of(page,3));
	}
	
}
