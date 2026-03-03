package com.tayeb.joueurs;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import com.tayeb.joueurs.entities.Joueur;
import com.tayeb.joueurs.service.JoueurService;

@SpringBootApplication
public class Joueurs2Application implements CommandLineRunner {

    @Autowired
    JoueurService joueurService;

    public static void main(String[] args) {
        SpringApplication.run(Joueurs2Application.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        /*joueurService.saveJoueur(new Joueur("Cristiano Ronaldo", 200000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Messi", 180000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Neymar", 150000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Mbappe", 220000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Benzema", 130000.0, new Date()));
        joueurService.saveJoueur(new Joueur("Salah", 160000.0, new Date()));*/
    }
}