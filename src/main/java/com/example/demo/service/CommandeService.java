package com.example.demo.service;

import com.example.demo.model.Commande;
import com.example.demo.repository.CommandeRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommandeService {
    private final CommandeRepository repository;

    public CommandeService(CommandeRepository repository) {
        this.repository = repository;
    }

    public List<Commande> findAll() { return repository.findAll(); }

    public Optional<Commande> findById(Long id) { return repository.findById(id); }

    public Commande save(Commande c) { return repository.save(c); }

    public void deleteById(Long id) { repository.deleteById(id); }
}
