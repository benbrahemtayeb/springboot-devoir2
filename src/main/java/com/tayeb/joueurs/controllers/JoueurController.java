package com.tayeb.joueurs.controllers;

import java.util.Date;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.*;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import com.tayeb.joueurs.entities.Joueur;
import com.tayeb.joueurs.service.JoueurService;

@Controller
public class JoueurController {

    @Autowired
    JoueurService joueurService;

    @RequestMapping("/ListJoueurs")
    public String listeJoueurs(ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "3") int size) {
        Page<Joueur> jous = joueurService.getAllJoueursParPage(page, size);
        modelMap.addAttribute("Joueurs", jous);
        modelMap.addAttribute("pages", new int[jous.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listJoueurs";
    }

    @RequestMapping("/showCreate")
    public String showCreate() { return "createJoueur"; }

    @RequestMapping("/saveJoueur")
    public String saveJoueur(@ModelAttribute("Joueur") Joueur joueur,
            @RequestParam("date") String date, ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        joueur.setDateTransfert(dateformat.parse(date));
        Joueur saved = joueurService.saveJoueur(joueur);
        modelMap.addAttribute("msg", "Joueur enregistré avec Id " + saved.getIdJoueur());
        return "createJoueur";
    }

    @RequestMapping("/supprimerJoueur")
    public String supprimerJoueur(@RequestParam("id") Long id, ModelMap modelMap,
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "size", defaultValue = "3") int size) {
        joueurService.deleteJoueurById(id);
        Page<Joueur> jous = joueurService.getAllJoueursParPage(page, size);
        modelMap.addAttribute("Joueurs", jous);
        modelMap.addAttribute("pages", new int[jous.getTotalPages()]);
        modelMap.addAttribute("currentPage", page);
        modelMap.addAttribute("size", size);
        return "listJoueurs";
    }

    @RequestMapping("/modifierJoueur")
    public String editerJoueur(@RequestParam("id") Long id, ModelMap modelMap) {
        modelMap.addAttribute("Joueur", joueurService.getJoueur(id));
        return "editerJoueur";
    }

    @RequestMapping("/updateJoueur")
    public String updateJoueur(@ModelAttribute("Joueur") Joueur joueur,
            @RequestParam("date") String date, ModelMap modelMap) throws ParseException {
        SimpleDateFormat dateformat = new SimpleDateFormat("yyyy-MM-dd");
        joueur.setDateTransfert(dateformat.parse(date));
        joueurService.updateJoueur(joueur);
        Page<Joueur> jous = joueurService.getAllJoueursParPage(0, 3);
        modelMap.addAttribute("Joueurs", jous);
        modelMap.addAttribute("pages", new int[jous.getTotalPages()]);
        modelMap.addAttribute("currentPage", 0);
        modelMap.addAttribute("size", 3);
        return "listJoueurs";
    }
}