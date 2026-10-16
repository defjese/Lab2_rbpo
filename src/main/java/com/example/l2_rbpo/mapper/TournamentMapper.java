package com.example.l2_rbpo.mapper;

import com.example.l2_rbpo.dto.TournamentResponse;
import com.example.l2_rbpo.entity.Tournament;
import org.springframework.stereotype.Component;

@Component
public class TournamentMapper {

    public TournamentResponse toResponse(Tournament tournament) {
        return new TournamentResponse(
                tournament.getId(),
                tournament.getName(),
                tournament.getTeamLimit(),
                tournament.getStatus()
        );
    }
}