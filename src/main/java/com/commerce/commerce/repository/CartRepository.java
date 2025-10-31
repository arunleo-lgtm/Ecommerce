package com.commerce.commerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.commerce.commerce.model.CartPojo;

public interface CartRepository extends JpaRepository<CartPojo,Long>{

}
