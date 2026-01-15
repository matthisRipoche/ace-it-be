package com.ace_it_back.dto.match;

public record MatchDto(
        Long id,
        String location,
        String teamAwayName,
        Long teamHomeId,
        Boolean isWon) {

    public MatchDto(Long id, String location, String teamAwayName, Long teamHomeId, Boolean isWon) {
        this.id = id;
        this.location = location;
        this.teamAwayName = teamAwayName;
        this.teamHomeId = teamHomeId;
        this.isWon = isWon;
    }
}
