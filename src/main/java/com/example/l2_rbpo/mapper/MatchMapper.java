package com.example.l2_rbpo.mapper;

import com.example.l2_rbpo.dto.MatchResponse;
import com.example.l2_rbpo.entity.Match;
import org.springframework.stereotype.Component;

@Component
public class MatchMapper {

    public MatchResponse toResponse(Match match) {
        return new MatchResponse(
                match.getId(),
                match.getTournament().getId(),
                match.getTeam1().getId(),
                match.getTeam1().getName(),
                match.getTeam2().getId(),
                match.getTeam2().getName(),
                match.getTeam1Score(),
                match.getTeam2Score(),
                match.getStatus()
        );
    }
}