package com.ecartcode.ecart.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ecartcode.ecart.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long>{

	Optional<Order> findByReferenceId(String referenceId);
}
