package com.ace_it_back.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "profil")
public class Profil {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer number;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private Position position;

    @Column(precision = 4, scale = 1)
    private Integer height;

    // ✅ Relations
    @ManyToOne
    @JoinColumn(name = "teams_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_profil_team"))
    @JsonIgnoreProperties("coach")
    private Team team;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id", foreignKey = @ForeignKey(name = "fk_profil_user"))
    private User user;

    // ✅ Timestamps auto gérés
    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "player", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Statistic> statistics;

    // --- Enum interne pour la position ---
    public enum Position {
        LIBERO,
        PASSEUR,
        CENTRAL,
        RECEP_ATTAQUANT,
        POINTU
    }
}
