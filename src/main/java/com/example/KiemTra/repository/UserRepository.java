package com.example.KiemTra.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.KiemTra.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    User findByUsername(String username);

}
