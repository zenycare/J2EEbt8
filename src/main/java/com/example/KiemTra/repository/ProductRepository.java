package com.example.KiemTra.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import com.example.KiemTra.entity.Product;
import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {

    Page<Product> findByNameContaining(String keyword, Pageable pageable);

    Page<Product> findByCategoryId(int categoryId, Pageable pageable);

}
