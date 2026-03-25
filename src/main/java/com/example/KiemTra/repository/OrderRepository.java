package com.example.KiemTra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.KiemTra.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}