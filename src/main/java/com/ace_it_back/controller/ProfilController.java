package com.ace_it_back.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ace_it_back.model.Profil;
import com.ace_it_back.model.Statistic;
import com.ace_it_back.service.ProfilService;

@RestController
@RequestMapping("/api/profils")
@CrossOrigin(origins = "*")
public class ProfilController {

    @Autowired
    private ProfilService profilService;

    @GetMapping
    public List<Profil> getAllProfils() {
        return profilService.getAllProfils();
    }

    @GetMapping("/{id}")
    public Profil getProfilById(@PathVariable Long id) {
        return profilService.getProfilById(id);
    }

    @PostMapping
    public void createProfil(@RequestBody Profil profil) {
        profilService.createProfil(profil);
    }

    @PutMapping("/{id}")
    public Profil updateProfil(@PathVariable Long id, @RequestBody Profil profil) {
        return profilService.updateProfil(id, profil);
    }

    @DeleteMapping("/{id}")
    public void deleteProfil(@PathVariable Long id) {
        profilService.deleteProfil(id);
    }

    @GetMapping("/{id}/statistics")
    public List<Statistic> getStatisticsByPlayerId(@PathVariable Long id) {
        return profilService.getStatisticsByPlayerId(id);
    }

    @GetMapping("/{id}/is-coach")
    public boolean isCoach(@PathVariable Long id) {
        return profilService.isCoach(id);
    }
}
