package com.commerce.commerce.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.commerce.commerce.model.EcommercePojo;
@Repository
public interface EcommerceRepository extends JpaRepository<EcommercePojo,Integer>{

	Optional<EcommercePojo> findById(Integer phoneNumber);


}
