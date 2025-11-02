package com.example.tp_10.model;


import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double solde;
    // COURANT | EPARGNE
    private String type;

    private LocalDate dateCreation = LocalDate.now();

    // getters/setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public double getSolde() { return solde; }
    public void setSolde(double solde) { this.solde = solde; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public LocalDate getDateCreation() { return dateCreation; }
    public void setDateCreation(LocalDate dateCreation) { this.dateCreation = dateCreation; }
}
