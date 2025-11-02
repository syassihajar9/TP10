package com.example.tp_10;

import com.example.tp_10.model.Compte;
import com.example.tp_10.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedData {
    @Bean CommandLineRunner init(CompteRepository repo){
        return args -> {
            Compte a = new Compte(); a.setSolde(3000); a.setType("COURANT"); repo.save(a);
            Compte b = new Compte(); b.setSolde(5200); b.setType("EPARGNE"); repo.save(b);
        };
    }
}
