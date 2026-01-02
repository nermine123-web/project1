package com.example.demo.repository;

import com.example.demo.model.Espece;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EspeceRepository extends JpaRepository<Espece, Long> {
}
