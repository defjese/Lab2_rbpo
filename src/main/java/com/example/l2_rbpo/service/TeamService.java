package com.example.l2_rbpo.service;

import com.example.l2_rbpo.dto.TeamCreateRequest;
import com.example.l2_rbpo.dto.TeamPatchRequest;
import com.example.l2_rbpo.entity.Team;
import com.example.l2_rbpo.entity.User;
import com.example.l2_rbpo.repository.MatchRepository;
import com.example.l2_rbpo.repository.TeamApplicationRepository;
import com.example.l2_rbpo.repository.TeamRepository;
import com.example.l2_rbpo.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class TeamService {

    private final TeamRepository teamRepository;
    private final UserRepository userRepository;
    private final TeamApplicationRepository applicationRepository;
    private final MatchRepository matchRepository;

    public TeamService(
            TeamRepository teamRepository,
            UserRepository userRepository,
            TeamApplicationRepository applicationRepository,
            MatchRepository matchRepository
    ) {
        this.teamRepository = teamRepository;
        this.userRepository = userRepository;
        this.applicationRepository = applicationRepository;
        this.matchRepository = matchRepository;
    }

    @Transactional(readOnly = true)
    public List<Team> findAll() {
        return teamRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Team findById(Long id) {
        return getTeam(id);
    }

    public Team create(TeamCreateRequest request) {
        User captain = getUser(request.captainId(), "Captain not found");

        Team team = new Team();
        team.setName(request.name());
        team.setCaptain(captain);
        team.getMembers().addAll(buildMembers(captain, request.memberIds()));

        return teamRepository.save(team);
    }

    public Team update(Long id, TeamPatchRequest request) {
        Team team = getTeam(id);

        if (request.name() != null) {
            team.setName(request.name());
        }

        User captain = team.getCaptain();
        if (request.captainId() != null) {
            captain = getUser(request.captainId(), "Captain not found");
            team.setCaptain(captain);
        }

        if (request.memberIds() != null || request.captainId() != null) {
            List<Long> memberIds = request.memberIds();
            if (memberIds == null) {
                memberIds = team.getMembers().stream()
                        .map(User::getId)
                        .toList();
            }
            List<User> members = buildMembers(captain, memberIds);
            team.getMembers().clear();
            team.getMembers().addAll(members);
        }

        return teamRepository.save(team);
    }

    public void delete(Long id) {
        Team team = getTeam(id);

        matchRepository.deleteByTeam1IdOrTeam2Id(id, id);
        applicationRepository.deleteByTeamId(id);
        teamRepository.delete(team);
    }

    private List<User> buildMembers(User captain, List<Long> memberIds) {
        Set<Long> ids = new LinkedHashSet<>();
        ids.add(captain.getId());
        if (memberIds != null) {
            ids.addAll(memberIds);
        }

        List<User> members = new ArrayList<>();
        for (Long memberId : ids) {
            if (memberId.equals(captain.getId())) {
                members.add(captain);
            } else {
                members.add(getUser(memberId, "Team member not found"));
            }
        }
        return members;
    }

    private Team getTeam(Long id) {
        return teamRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Team not found"
                ));
    }

    private User getUser(Long id, String message) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        message
                ));
    }
}