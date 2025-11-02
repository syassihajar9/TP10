package com.example.tp_10.repository;

import com.example.tp_10.model.Compte;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompteRepository extends JpaRepository<Compte, Long> { }