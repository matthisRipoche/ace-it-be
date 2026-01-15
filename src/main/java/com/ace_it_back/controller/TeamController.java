package com.ace_it_back.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.ace_it_back.model.Match;
import com.ace_it_back.model.Profil;
import com.ace_it_back.model.Team;
import com.ace_it_back.service.team.TeamService;
import com.ace_it_back.service.team.TeamMatchesStatsService;
import com.ace_it_back.dto.team.TeamStatsDto;

@RestController
@RequestMapping("/api/teams")
@CrossOrigin(origins = "*")
public class TeamController {

    private TeamService teamService;
    private TeamMatchesStatsService teamMatchesStatsService;

    @Autowired
    private TeamController(
            TeamService teamService,
            TeamMatchesStatsService teamMatchesStatsService) {
        this.teamService = teamService;
        this.teamMatchesStatsService = teamMatchesStatsService;
    }

    @GetMapping
    public List<Team> getAllTeams() {
        return teamService.getAllTeams();
    }

    @GetMapping("/{teamId}")
    public Team getTeamById(@PathVariable Long teamId) {
        return teamService.getTeamById(teamId);
    }

    @PostMapping
    public Team createTeam(@RequestBody Team team) {
        return teamService.createTeam(team);
    }

    @PutMapping("/{teamId}")
    public Team updateTeam(@PathVariable Long teamId, @RequestBody Team team) {
        return teamService.updateTeam(teamId, team);
    }

    @DeleteMapping("/{teamId}")
    public void deleteTeam(@PathVariable Long teamId) {
        teamService.deleteTeam(teamId);
    }

    @GetMapping("/{teamId}/players")
    public List<Profil> getPlayersByTeamId(@PathVariable Long teamId) {
        return teamService.getPlayersByTeamId(teamId);
    }

    @GetMapping("/{teamId}/matches")
    public List<Match> getMatchesByTeamId(@PathVariable Long teamId) {
        return teamService.getMatchesByTeamId(teamId);
    }

    @GetMapping("/{teamId}/matches-stats")
    public TeamStatsDto getMatchesStatsByTeamId(@PathVariable Long teamId) {
        return teamMatchesStatsService.getMatchesStatsByTeamId(teamId);
    }
}
