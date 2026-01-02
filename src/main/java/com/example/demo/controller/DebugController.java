package com.example.demo.controller;

import com.example.demo.repository.ClientRepository;
import com.example.demo.repository.ProduitRepository;
import com.example.demo.repository.CommandeRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/debug")
public class DebugController {

    private final ClientRepository clientRepo;
    private final ProduitRepository produitRepo;
    private final CommandeRepository commandeRepo;
    private final JdbcTemplate jdbcTemplate;

    public DebugController(ClientRepository clientRepo, ProduitRepository produitRepo, CommandeRepository commandeRepo, JdbcTemplate jdbcTemplate) {
        this.clientRepo = clientRepo;
        this.produitRepo = produitRepo;
        this.commandeRepo = commandeRepo;
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/counts")
    public Map<String, Long> counts() {
        Map<String, Long> m = new HashMap<>();
        m.put("clients", clientRepo.count());
        m.put("produits", produitRepo.count());
        m.put("commandes", commandeRepo.count());
        return m;
    }

    @GetMapping("/dbinfo")
    public Map<String, Object> dbinfo() {
        Map<String, Object> m = new HashMap<>();
        // current database
        String db = jdbcTemplate.queryForObject("SELECT DATABASE()", String.class);
        m.put("database", db);
        // list tables
        java.util.List<String> tables = jdbcTemplate.queryForList("SHOW TABLES", String.class);
        m.put("tables", tables);
        // optional counts for known tables (if present)
        Map<String, Long> counts = new HashMap<>();
        for (String t : new String[]{"clients","produits","commandes"}) {
            if (tables.contains(t)) {
                try {
                    Long c = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM `" + t + "`", Long.class);
                    counts.put(t, c);
                } catch (Exception ex) {
                    counts.put(t, -1L);
                }
            }
        }
        m.put("knownTableCounts", counts);
        return m;
    }
}
