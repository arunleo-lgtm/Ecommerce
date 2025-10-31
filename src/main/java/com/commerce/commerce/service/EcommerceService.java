package com.commerce.commerce.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.commerce.commerce.model.EcommercePojo;
import com.commerce.commerce.repository.EcommerceRepository;
@Service
public class EcommerceService {
 @Autowired
static
 EcommerceRepository ecommerceRepository;
 	public EcommercePojo register(EcommercePojo ecommerceDto) {
		// TODO Auto-generated method stub
 		return ecommerceRepository.save(ecommerceDto);
	}
	public EcommercePojo login(Integer phoneNumber, String password) {
		EcommercePojo user = ecommerceRepository.findById(phoneNumber).orElse(null);
		if (user != null && user.getPassword().equals(password)) {
		    return user;
		} else {
		    return null;
		}
	}
}