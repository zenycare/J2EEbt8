package com.example.KiemTra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.KiemTra.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}