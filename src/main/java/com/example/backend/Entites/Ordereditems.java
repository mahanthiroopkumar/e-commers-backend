package com.example.backend.Entites;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Ordereditems {
    
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int ordereditemid;
	
	@ManyToOne
	@JoinColumn(name="orderid")
	@JsonIgnore
	private Orders orders;
	
	@ManyToOne
	@JoinColumn(name="productid")
	private Products products;
    
	private int quantity;
	
	public int getOrdereditemid() {
		return ordereditemid;
	}

	public void setOrdereditemid(int ordereditemid) {
		this.ordereditemid = ordereditemid;
	}

	public Orders getOrders() {
		return orders;
	}

	public void setOrders(Orders orders) {
		this.orders = orders;
	}

	public Products getProducts() {
		return products;
	}

	public void setProducts(Products products) {
		this.products = products;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
}
