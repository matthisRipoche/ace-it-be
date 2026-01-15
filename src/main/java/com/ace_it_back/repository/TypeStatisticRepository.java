package com.ace_it_back.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ace_it_back.model.TypeStatistic;

import java.util.List;

@Repository
public interface TypeStatisticRepository extends JpaRepository<TypeStatistic, Long> {
    List<TypeStatistic> findByTeamId(Long teamId);
}
