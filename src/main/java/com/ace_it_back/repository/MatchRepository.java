package com.ace_it_back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ace_it_back.model.Match;

import java.util.List;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {
    List<Match> findByTeamHomeIdOrderByDateDesc(Long teamHomeId);

    int countByTeamHomeIdAndIsWon(Long teamHomeId, Boolean isWon);
}
