package com.example.KiemTra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.KiemTra.entity.OrderDetail;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {
}