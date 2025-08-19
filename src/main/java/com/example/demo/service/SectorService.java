package com.example.demo.service;

import com.example.demo.entity.Sector;
import com.example.demo.repository.SectorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class SectorService {

    private final SectorRepository repo;

    public SectorService(SectorRepository repo) {
        this.repo = repo;
    }

    public List<Sector> findAll() {
        return repo.findAll();
    }

    public Sector findById(Integer id) {
        return repo.findById(id).orElse(null);
    }

    public Sector save(Sector s) {
        return repo.save(s); // Create ou update selon si s.getId() est null ou pas
    }

    public void delete(Integer id) {
        repo.deleteById(id);
    }
}
