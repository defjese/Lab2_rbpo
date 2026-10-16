package com.example.l2_rbpo.repository;

import com.example.l2_rbpo.entity.ApplicationStatus;
import com.example.l2_rbpo.entity.TeamApplication;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamApplicationRepository
        extends JpaRepository<TeamApplication, Long> {

    @Override
    @EntityGraph(attributePaths = {"team", "tournament"})
    List<TeamApplication> findAll();

    @Override
    @EntityGraph(attributePaths = {"team", "tournament"})
    Optional<TeamApplication> findById(Long id);

    Optional<TeamApplication> findByTeamIdAndTournamentId(
            Long teamId,
            Long tournamentId
    );

    long countByTournamentIdAndStatus(
            Long tournamentId,
            ApplicationStatus status
    );

    void deleteByTeamId(Long teamId);

    void deleteByTournamentId(Long tournamentId);
}