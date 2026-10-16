package com.example.l2_rbpo.mapper;

import com.example.l2_rbpo.dto.TeamApplicationResponse;
import com.example.l2_rbpo.entity.TeamApplication;
import org.springframework.stereotype.Component;

@Component
public class TeamApplicationMapper {

    public TeamApplicationResponse toResponse(TeamApplication application) {
        return new TeamApplicationResponse(
                application.getId(),
                application.getTeam().getId(),
                application.getTeam().getName(),
                application.getTournament().getId(),
                application.getTournament().getName(),
                application.getStatus()
        );
    }
}