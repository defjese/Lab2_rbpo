package com.example.l2_rbpo.repository;

import com.example.l2_rbpo.entity.Match;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface MatchRepository extends JpaRepository<Match, Long> {

    @Override
    @EntityGraph(attributePaths = {"tournament", "team1", "team2"})
    List<Match> findAll();

    @Override
    @EntityGraph(attributePaths = {"tournament", "team1", "team2"})
    Optional<Match> findById(Long id);

    void deleteByTournamentId(Long tournamentId);

    void deleteByTeam1IdOrTeam2Id(Long team1Id, Long team2Id);
}