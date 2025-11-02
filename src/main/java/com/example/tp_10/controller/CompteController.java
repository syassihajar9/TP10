package com.example.tp_10.controller;

import com.example.tp_10.model.Compte;
import com.example.tp_10.repository.CompteRepository;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/accounts",
        produces = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
public class CompteController {

    private final CompteRepository repo;
    public CompteController(CompteRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Compte> list() {
        return repo.findAll();
    }

    @PostMapping(consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public Compte create(@RequestBody Compte c) {
        return repo.save(c);
    }

    @PutMapping(value="/{id}", consumes = {MediaType.APPLICATION_JSON_VALUE, MediaType.APPLICATION_XML_VALUE})
    public Compte update(@PathVariable Long id, @RequestBody Compte c) {
        c.setId(id);
        return repo.save(c);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        repo.deleteById(id);
    }
}
