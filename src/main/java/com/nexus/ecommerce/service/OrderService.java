package com.nexus.ecommerce.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nexus.ecommerce.model.Order;
import com.nexus.ecommerce.model.OrderItem;
import com.nexus.ecommerce.model.Product;
import com.nexus.ecommerce.model.User;
import com.nexus.ecommerce.repository.OrderRepository;
import com.nexus.ecommerce.repository.ProductRepository;

@Service
public class OrderService {

	@Autowired
	private OrderRepository orderrepo;
	@Autowired
	private ProductRepository productrepo;
	
	@Transactional // Critical: Ensures database consistency
    public Order placeOrder(User user, List<OrderItem> items) {
        Order order = new Order();
        order.setUser(user);
        order.setOrderDate(LocalDateTime.now());
        
        double total = 0;
        List<OrderItem> savedItems = new ArrayList<>();

        for (OrderItem item : items) {
            Product product = productrepo.findById(item.getProduct().getId())
                    .orElseThrow(() -> new RuntimeException("Product not found"));

            // Check Stock
            if (product.getStockQuantity() < item.getQuantity()) {
                throw new RuntimeException("Out of stock: " + product.getName());
            }

            // Update Stock
            product.setStockQuantity(product.getStockQuantity() - item.getQuantity());
            productrepo.save(product);

            total += product.getPrice() * item.getQuantity();
            item.setOrder(order);
            savedItems.add(item);
        }

        order.setTotalAmount(total);
        order.setItems(savedItems);
        return orderrepo.save(order);
    }
}
