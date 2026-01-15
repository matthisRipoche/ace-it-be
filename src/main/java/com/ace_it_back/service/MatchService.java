package com.ace_it_back.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ace_it_back.model.Match;
import com.ace_it_back.repository.MatchRepository;
import com.ace_it_back.repository.TeamRepository;

@Service
public class MatchService {

    private TeamRepository teamRepository;
    private MatchRepository matchRepository;

    @Autowired
    public MatchService(
            MatchRepository matchRepository,
            TeamRepository teamRepository) {
        this.matchRepository = matchRepository;
        this.teamRepository = teamRepository;
    }

    public List<Match> getAllMatches() {
        return matchRepository.findAll();
    }

    public Match getMatchById(Long id) {
        return matchRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Match not found"));
    }

    public Match createMatch(Match match) {

        // On vérifie que l'équipe existe dans le repository
        if (!teamRepository.existsById(match.getTeamHome().getId())) {
            throw new RuntimeException("Team not found with id : " + match.getTeamHome().getId());
        }

        return matchRepository.save(match);
    }

    public Match updateMatch(Long id, Match match) {

        // On vérifie que l'équipe existe dans le repository
        if (!teamRepository.existsById(match.getTeamHome().getId())) {
            throw new RuntimeException("Team not found with id : " + match.getTeamHome().getId());
        }

        Match existingMatch = matchRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Match not found"));

        existingMatch.setTeamHome(match.getTeamHome());
        existingMatch.setTeamAwayName(match.getTeamAwayName());
        existingMatch.setDate(match.getDate());
        existingMatch.setLocation(match.getLocation());

        return matchRepository.save(existingMatch);
    }
}
