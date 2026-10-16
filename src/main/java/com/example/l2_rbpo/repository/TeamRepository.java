package com.example.l2_rbpo.repository;

import com.example.l2_rbpo.entity.Team;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TeamRepository extends JpaRepository<Team, Long> {

    @Override
    @EntityGraph(attributePaths = {"captain", "members"})
    List<Team> findAll();

    @Override
    @EntityGraph(attributePaths = {"captain", "members"})
    Optional<Team> findById(Long id);

    boolean existsByCaptainId(Long captainId);

    List<Team> findByMembersId(Long userId);

    boolean existsByName(String name);
}