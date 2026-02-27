package com.nexus.ecommerce.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.nexus.ecommerce.model.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

}
