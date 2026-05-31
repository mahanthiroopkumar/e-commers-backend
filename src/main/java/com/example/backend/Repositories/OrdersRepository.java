package com.example.backend.Repositories;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.Entites.Orders;


@Repository
public interface OrdersRepository extends JpaRepository<Orders,Integer> {
	
    Page<Orders> findByUsername(String username,PageRequest pageRequest);
}
