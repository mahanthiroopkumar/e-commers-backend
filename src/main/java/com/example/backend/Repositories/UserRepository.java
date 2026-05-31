package com.example.backend.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.backend.Entites.Users;


@Repository
public interface UserRepository extends JpaRepository<Users,String> {
     Users findByUsername(String username);
}
