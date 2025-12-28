package com.example.store.repository;

import com.example.store.model.Order;
import org.hibernate.boot.models.JpaAnnotations;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
}
