package com.example.backend.Entites;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Transient;

@Entity
public class Products {
   
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int productid;
	private String productname;
	private int price;
	private String category;
	private int quantity;
	
	@JsonIgnore
	@Lob
	@Column(name = "image", columnDefinition = "MEDIUMBLOB")
	private byte[] image;
	
	public byte[] getImage() {
		return image;
	}
	public void setImage(byte[] imagetype) {
		this.image = imagetype;
	}
	public int getProductid() {
		return productid;
	}
	public void setProductid(int productid) {
		this.productid = productid;
	}
	public String getProductname() {
		return productname;
	}
	public void setProductname(String productname) {
		this.productname = productname;
	}
	public int getPrice() {
		return price;
	}
	public void setPrice(int price) {
		this.price = price;
	}
	public String getCategory() {
		return category;
	}
	public void setCategory(String category) {
		this.category = category;
	}
	public int getQuantity() {
		return quantity;
	}
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
	
	@OneToMany(mappedBy = "products", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Cart> cartItems;
	
	@OneToMany(mappedBy = "products", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<Ordereditems> orderedItems;
	
	
	@Transient
	private String imagepath;

	public String getImagepath() {
		return imagepath;
	}
	public void setImagepath(String imagepath) {
		this.imagepath = imagepath;
	}	
	
	private String imagetype;
	
	public String getImagetype() {
		return imagetype;
	}
	public void setImagetype(String imagetype) {
		this.imagetype = imagetype;
	}

	
	
}
