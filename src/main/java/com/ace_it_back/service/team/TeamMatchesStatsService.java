package com.ace_it_back.service.team;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ace_it_back.model.Match;
import com.ace_it_back.model.Team;
import com.ace_it_back.repository.MatchRepository;
import com.ace_it_back.repository.TeamRepository;
import com.ace_it_back.dto.match.MatchDto;
import com.ace_it_back.dto.team.TeamStatsDto;

import java.util.stream.Collectors;

@Service
public class TeamMatchesStatsService {

    private final TeamRepository teamRepository;
    private final MatchRepository matchRepository;

    public TeamMatchesStatsService(
            TeamRepository teamRepository,
            MatchRepository matchRepository) {
        this.teamRepository = teamRepository;
        this.matchRepository = matchRepository;
    }

    public TeamStatsDto getMatchesStatsByTeamId(Long id) {

        Team team = teamRepository.findTeamById(id)
                .orElseThrow(() -> new RuntimeException("Team not found with id: " + id));

        List<Match> matches = matchRepository.findByTeamHomeIdOrderByDateDesc(team.getId());

        int numberOfMatchesWon = getNumberOfMatchesWon(team.getId());
        int numberOfMatchesLost = getNumberOfMatchesLost(team.getId());
        List<MatchDto> matchDtos = matches.stream()
                .map(match -> new MatchDto(match.getId(), match.getLocation(), match.getTeamAwayName(),
                        match.getTeamHome().getId(), match.getIsWon()))
                .collect(Collectors.toList());

        return new TeamStatsDto(numberOfMatchesWon, numberOfMatchesLost, matchDtos);
    }

    private int getNumberOfMatchesWon(Long id) {
        return matchRepository.countByTeamHomeIdAndIsWon(id, true);
    }

    private int getNumberOfMatchesLost(Long id) {
        return matchRepository.countByTeamHomeIdAndIsWon(id, false);
    }
}
