package com.example.demo.repository;

import com.example.demo.entity.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SectorRepository extends JpaRepository<Sector, Integer> {
    boolean existsByNameIgnoreCase(String name);
}