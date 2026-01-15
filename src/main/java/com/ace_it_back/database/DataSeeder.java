package com.ace_it_back.database;

import com.ace_it_back.model.*;
import com.ace_it_back.repository.*;
import com.github.javafaker.Faker;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Configuration
public class DataSeeder {

    private final PasswordEncoder passwordEncoder;

    public DataSeeder(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Bean
    CommandLineRunner initDatabase(
            UserRepository userRepository,
            ProfilRepository profilRepository,
            MatchRepository matchRepository,
            TypeStatisticRepository typeStatRepository,
            StatisticRepository statisticRepository,
            TeamRepository teamRepository) {

        return args -> {
            Faker faker = new Faker();

            // --- USERS ---
            List<User> users = new ArrayList<>();
            for (int i = 0; i < 10; i++) {
                User user = new User();
                user.setFirstName(faker.name().firstName());
                user.setLastName(faker.name().lastName());
                user.setEmail(faker.internet().emailAddress());
                user.setPassword(passwordEncoder.encode("a"));
                user.setRole("USER");
                user.setCreatedAt(LocalDateTime.now());
                user.setUpdatedAt(LocalDateTime.now());
                userRepository.save(user);
                users.add(user);
            }

            // Utilisateur test
            User testUser = new User();
            testUser.setFirstName("Matthis");
            testUser.setLastName("Ripoche");
            testUser.setEmail("user@user.com");
            testUser.setPassword(passwordEncoder.encode("user"));
            testUser.setRole("USER");
            testUser.setCreatedAt(LocalDateTime.now());
            testUser.setUpdatedAt(LocalDateTime.now());
            userRepository.save(testUser);
            users.add(testUser);

            // Admin test
            User adminTest = new User();
            adminTest.setFirstName("AdminTest");
            adminTest.setLastName("AdminTest");
            adminTest.setEmail("admin@admin.com");
            adminTest.setPassword(passwordEncoder.encode("admin"));
            adminTest.setRole("ADMIN");
            adminTest.setCreatedAt(LocalDateTime.now());
            adminTest.setUpdatedAt(LocalDateTime.now());
            userRepository.save(adminTest);
            users.add(adminTest);

            System.out.println("✅ Utilisateurs générés en base !");

            // --- TEAMS & PROFILES ---
            List<Team> teams = new ArrayList<>();
            for (int i = 0; i < 5; i++) {
                Team team = new Team();
                team.setName(faker.team().name());
                team.setDivision(faker.options().option("SENIOR", "JUNIOR", "CADET"));
                team.setTeamPicturePath(faker.avatar().image());
                teamRepository.save(team);
                teams.add(team);

                // Joueurs
                for (int j = 0; j < 6; j++) {
                    Profil profil = new Profil();
                    profil.setNumber(faker.number().numberBetween(1, 99));
                    profil.setPosition(Profil.Position.valueOf(
                            faker.options().option("LIBERO", "PASSEUR", "CENTRAL", "RECEP_ATTAQUANT", "POINTU")));
                    profil.setHeight(faker.number().numberBetween(160, 210));
                    profil.setTeam(team);
                    profil.setUser(users.get(faker.number().numberBetween(0, users.size())));
                    profilRepository.save(profil);
                }

                // Coach
                Profil coach = new Profil();
                coach.setNumber(faker.number().numberBetween(1, 99));
                coach.setHeight(faker.number().numberBetween(160, 210));
                coach.setTeam(team);
                coach.setUser(testUser);
                profilRepository.save(coach);

                team.setCoach(coach);
                teamRepository.save(team);
            }

            // --- MATCHES ---
            List<Match> allMatches = new ArrayList<>();
            for (int i = 0; i < 100; i++) {
                Match match = new Match();
                match.setTeamHome(teams.get(faker.number().numberBetween(0, teams.size())));
                match.setTeamAwayName(faker.team().name());
                match.setIsWon(faker.bool().bool());
                match.setDate(faker.date().future(30, java.util.concurrent.TimeUnit.DAYS)
                        .toInstant().atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
                match.setLocation(faker.address().fullAddress());
                matchRepository.save(match);
                allMatches.add(match);
            }

            // --- TYPE_STATISTIC ---
            String[] types = { "Service", "Réception", "Attaque", "Bloc" };
            List<TypeStatistic> typeStats = new ArrayList<>();
            for (String type : types) {
                TypeStatistic ts = new TypeStatistic();
                ts.setName(type);
                ts.setDescription(type + " stats");
                ts.setTeam(teams.get(0)); // assigné à la première team
                typeStatRepository.save(ts);
                typeStats.add(ts);
            }

            // --- STATISTICS ALÉATOIRES ---
            List<Profil> allProfils = profilRepository.findAll();
            for (int i = 0; i < 20; i++) {
                Statistic stat = new Statistic();
                stat.setValue(faker.number().numberBetween(0, 10));
                stat.setType(typeStats.get(faker.number().numberBetween(0, typeStats.size())));
                stat.setPlayer(allProfils.get(faker.number().numberBetween(0, allProfils.size())));
                stat.setMatch(allMatches.get(faker.number().numberBetween(0, allMatches.size())));
                statisticRepository.save(stat);
            }

            // --- STATISTICS POUR user@user.com ---
            List<Profil> testUserProfils = profilRepository.findByUserId(testUser.getId());
            for (Profil profil : testUserProfils) {
                Team profilTeam = profil.getTeam();
                List<Match> profilMatches = matchRepository.findByTeamHomeIdOrderByDateDesc(profilTeam.getId());

                List<Statistic> stats = new ArrayList<>();
                int count = Math.min(30, profilMatches.size()); // on ne peut pas dépasser le nombre de matchs

                for (int i = 0; i < count; i++) {
                    Statistic stat = new Statistic();
                    stat.setValue(faker.number().numberBetween(0, 100));
                    stat.setType(typeStats.get(faker.number().numberBetween(0, typeStats.size())));
                    stat.setPlayer(profil);
                    stat.setMatch(profilMatches.get(faker.number().numberBetween(0, profilMatches.size())));
                    stats.add(stat);
                }

                statisticRepository.saveAll(stats);
            }

            System.out.println("✅ Seed terminé !");
        };
    }
}
