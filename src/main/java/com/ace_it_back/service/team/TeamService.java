package com.ace_it_back.service.team;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ace_it_back.model.Match;
import com.ace_it_back.model.Profil;
import com.ace_it_back.model.Team;
import com.ace_it_back.repository.MatchRepository;
import com.ace_it_back.repository.ProfilRepository;
import com.ace_it_back.repository.TeamRepository;

@Service
public class TeamService {

    private TeamRepository teamRepository;
    private ProfilRepository profilRepository;
    private MatchRepository matchRepository;

    public TeamService(
            TeamRepository teamRepository,
            ProfilRepository profilRepository,
            MatchRepository matchRepository) {
        this.teamRepository = teamRepository;
        this.profilRepository = profilRepository;
        this.matchRepository = matchRepository;
    }

    /**
     * Récupère toutes les équipes
     * 
     * @return
     */
    public List<Team> getAllTeams() {
        return teamRepository.findAll();
    }

    /**
     * Récupère une équipe par son id
     * 
     * @param id
     * @return
     */
    public Team getTeamById(Long id) {
        return teamRepository.findTeamById(id).orElse(null);
    }

    /**
     * Créé une équipe
     * 
     * @param team
     * @return
     */
    public Team createTeam(Team team) {

        // On vérifie qu'il n'existe pas déja une équipe avec le même nom
        if (teamRepository.findTeamByName(team.getName()).isPresent()) {
            throw new RuntimeException("Team already exists : " + team.getName());
        }

        return teamRepository.save(team);
    }

    /**
     * Edite une équipe
     * 
     * @param id
     * @param team
     * @return
     */
    public Team updateTeam(Long id, Team team) {
        Team existingTeam = teamRepository.findTeamById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));

        Profil existingCoach = profilRepository.findById(existingTeam.getCoach().getId())
                .orElseThrow(() -> new RuntimeException("Coach not found with id: " + existingTeam.getCoach().getId()));

        if (!existingCoach.getTeam().equals(existingTeam)) {
            throw new RuntimeException("Profil not found to be coach with id : " + team.getCoach().getId());
        }

        existingTeam.setName(team.getName());
        existingTeam.setDivision(team.getDivision());
        existingTeam.setTeamPicturePath(team.getTeamPicturePath());
        existingTeam.setCoach(team.getCoach());

        return teamRepository.save(existingTeam);
    }

    /**
     * Supprime une équipe
     * 
     * @param id
     */
    public void deleteTeam(Long id) {
        teamRepository.deleteById(id);
    }

    /**
     * Récupère les joueurs d'une équipe
     * 
     * @param id
     * @return
     */
    public List<Profil> getPlayersByTeamId(Long id) {
        return profilRepository.findByTeamId(id);
    }

    /**
     * Récupère les matchs d'une équipe
     * 
     * @param id
     * @return
     */
    public List<Match> getMatchesByTeamId(Long id) {
        return matchRepository.findByTeamHomeIdOrderByDateDesc(id);
    }
}
