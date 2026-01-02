package com.example.demo.service;

import com.example.demo.model.Produit;
import com.example.demo.repository.ProduitRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProduitService {
    private final ProduitRepository repository;

    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    public List<Produit> findAll() { return repository.findAll(); }

    public Optional<Produit> findById(Long id) { return repository.findById(id); }

    public Produit save(Produit p) { return repository.save(p); }

    public void deleteById(Long id) { repository.deleteById(id); }
}
