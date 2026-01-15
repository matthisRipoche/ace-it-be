package com.ace_it_back.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ace_it_back.model.Profil;
import com.ace_it_back.model.Statistic;
import com.ace_it_back.repository.ProfilRepository;
import com.ace_it_back.repository.StatisticRepository;
import com.ace_it_back.repository.TeamRepository;
import com.ace_it_back.repository.UserRepository;

@Service
public class ProfilService {

    private UserRepository userRepository;
    private ProfilRepository profilRepository;
    private TeamRepository teamRepository;
    private StatisticRepository statisticRepository;

    @Autowired
    private ProfilService(
            UserRepository userRepository,
            ProfilRepository profilRepository,
            TeamRepository teamRepository,
            StatisticRepository statisticRepository) {
        this.userRepository = userRepository;
        this.profilRepository = profilRepository;
        this.teamRepository = teamRepository;
        this.statisticRepository = statisticRepository;
    }

    public List<Profil> getAllProfils() {
        return profilRepository.findAll();
    }

    public Profil getProfilById(Long id) {
        return profilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil not found"));
    }

    /**
     * Créé un profil en vérifiant
     * 
     * @param profil
     * @return
     */
    public Profil createProfil(Profil profil) {
        // @todo : érifier si un profil de l'utilisateur est dans la meme equipe ?

        if (!userRepository.getUserById(profil.getUser().getId()).isPresent()) {
            throw new RuntimeException("User not found : " + profil.getUser().getId());
        }

        if (!teamRepository.findTeamById(profil.getTeam().getId()).isPresent()) {
            throw new RuntimeException("Team not found : " + profil.getTeam().getId());
        }

        return profilRepository.save(profil);
    }

    /**
     * Update le profil sélectionné
     * 
     * @param id
     * @param profil
     * @return
     */
    public Profil updateProfil(Long id, Profil profil) {

        Profil existingProfil = profilRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Profil not found with id: " + id));

        // On vérifie si l'utilisateur existe
        if (!userRepository.getUserById(profil.getUser().getId()).isPresent()) {
            throw new RuntimeException("User not found : " + profil.getUser().getId());
        }

        // On vérifie si l'équipe existe
        if (!teamRepository.findTeamById(profil.getTeam().getId()).isPresent()) {
            throw new RuntimeException("Team not found : " + profil.getTeam().getId());
        }

        existingProfil.setNumber(profil.getNumber());
        existingProfil.setPosition(profil.getPosition());
        existingProfil.setHeight(profil.getHeight());
        existingProfil.setTeam(profil.getTeam());
        existingProfil.setUser(profil.getUser());

        return profilRepository.save(existingProfil);
    }

    /**
     * Supprime le profil sélectionné
     * 
     * @param id
     */
    public void deleteProfil(Long id) {
        profilRepository.deleteById(id);
    }

    public List<Statistic> getStatisticsByPlayerId(Long id) {
        return statisticRepository.findByPlayerId(id);
    }

    public boolean isCoach(Long profilId) {
        Profil profil = profilRepository.findById(profilId)
                .orElseThrow(() -> new RuntimeException("Profil not found with id: " + profilId));

        if (profil.getTeam() == null || profil.getTeam().getCoach() == null) {
            return false;
        }

        return profil.getTeam().getCoach().getId().equals(profilId);
    }

}
