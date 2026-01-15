package com.ace_it_back.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ace_it_back.model.Profil;

@Repository
public interface ProfilRepository extends JpaRepository<Profil, Long> {
    List<Profil> findByTeamId(Long teamId);

    List<Profil> findByUserId(Long userId);
}
