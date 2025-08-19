package com.example.demo.repository;

import com.example.demo.entity.Classe;
import com.example.demo.entity.Sector;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ClasseRepository extends JpaRepository<Classe, Integer> {
    List<Classe> findBySector(Sector sector);
}