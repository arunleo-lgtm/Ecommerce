package com.commerce.commerce.controller;

import org.apache.catalina.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.commerce.commerce.model.CartPojo;
import com.commerce.commerce.model.EcommercePojo;
import com.commerce.commerce.service.CartService;
import com.commerce.commerce.service.EcommerceService;

@RestController
	@RequestMapping("/api/cart")
	public class CartController {

	    @Autowired
	    private CartService cartService;
	    @Autowired
	    private EcommercePojo ecommercePojo;

	    @PostMapping("/add/{phoneNumber}/{password}")
	    public CartPojo addToCart(@PathVariable Integer phoneNumber,@PathVariable String password,@RequestBody CartPojo cartItem) {
	        EcommercePojo user = EcommerceService.login(phoneNumber,password);
	        if (user == null) {
	            throw new RuntimeException("Invalid phonenumber or password!");
	        }

	        // Assign the logged-in user to the cart item before saving
	        cartItem.setUser(user);
	        return cartService.addToCart(cartItem, user);
	    }

	    @GetMapping("/{email}")
	    public List<CartItem> getCart(@PathVariable String email) {
	        User user = userService.login(email, ""); // fetch by email only
	        return cartService.getUserCart(user);
	    }
	}
}
