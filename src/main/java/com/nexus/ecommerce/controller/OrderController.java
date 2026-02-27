package com.nexus.ecommerce.controller;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nexus.ecommerce.model.Order;
import com.nexus.ecommerce.model.OrderItem;
import com.nexus.ecommerce.model.User;
import com.nexus.ecommerce.repository.OrderRepository;
import com.nexus.ecommerce.repository.UserRepository;
import com.nexus.ecommerce.service.OrderService;
@RestController
@RequestMapping("/api/orders")
public class OrderController {
	@Autowired
	private UserRepository userrepo;
	
	@Autowired 
	private OrderRepository orderrepo;
    @Autowired
    private OrderService orderService;

    @PostMapping("/place")
    public Order placeOrder(@RequestBody List<OrderItem> items, java.security.Principal principal) {
        // principal.getName() automatically gets the username (Devil or Devil1)
        String username = principal.getName();
        
        // Find the actual user from the database using their username
        User currentUser = userrepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
                
        return orderService.placeOrder(currentUser, items);
    }
    @GetMapping("/my-orders")
    public List<Order> getMyOrders(java.security.Principal principal) {
        String username = principal.getName();
        User currentUser = userrepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
                
        return orderrepo.findByUser(currentUser);
    }
}