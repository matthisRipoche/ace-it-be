package com.ace_it_back.dto.team;

import java.util.List;

import com.ace_it_back.dto.match.MatchDto;

public record TeamStatsDto(
                int wins,
                int losses,
                List<MatchDto> matches) {

        public TeamStatsDto(int wins, int losses, List<MatchDto> matches) {
                this.wins = wins;
                this.losses = losses;
                this.matches = matches;
        }

}
