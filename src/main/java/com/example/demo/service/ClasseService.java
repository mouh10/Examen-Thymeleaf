package com.example.demo.service;

import com.example.demo.entity.Classe;
import com.example.demo.entity.Sector;
import com.example.demo.repository.ClasseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class ClasseService {

    private final ClasseRepository repo;

    public ClasseService(ClasseRepository repo) {
        this.repo = repo;
    }

    public List<Classe> findAll() {
        return repo.findAll();
    }

    public Classe findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Classe save(Classe c) {
        return repo.save(c); // Create ou update selon si c.getId() est null ou pas
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }

    public List<Classe> findBySector(Sector s) {
        return repo.findBySector(s);
    }
}
