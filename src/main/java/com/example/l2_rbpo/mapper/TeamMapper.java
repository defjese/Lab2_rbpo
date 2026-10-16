package com.example.l2_rbpo.mapper;

import com.example.l2_rbpo.dto.TeamMemberResponse;
import com.example.l2_rbpo.dto.TeamResponse;
import com.example.l2_rbpo.entity.Team;
import org.springframework.stereotype.Component;

@Component
public class TeamMapper {

    public TeamResponse toResponse(Team team) {
        return new TeamResponse(
                team.getId(),
                team.getName(),
                team.getCaptain().getId(),
                team.getCaptain().getUsername(),
                team.getMembers().stream()
                        .map(member -> new TeamMemberResponse(
                                member.getId(),
                                member.getUsername(),
                                member.getDisplayName()
                        ))
                        .toList()
        );
    }
}