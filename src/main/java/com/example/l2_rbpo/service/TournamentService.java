package com.example.l2_rbpo.service;

import com.example.l2_rbpo.dto.TournamentCreateRequest;
import com.example.l2_rbpo.dto.TournamentPatchRequest;
import com.example.l2_rbpo.entity.ApplicationStatus;
import com.example.l2_rbpo.entity.Tournament;
import com.example.l2_rbpo.repository.MatchRepository;
import com.example.l2_rbpo.repository.TeamApplicationRepository;
import com.example.l2_rbpo.repository.TournamentRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@Transactional
public class TournamentService {

    private final TournamentRepository tournamentRepository;
    private final TeamApplicationRepository applicationRepository;
    private final MatchRepository matchRepository;

    public TournamentService(
            TournamentRepository tournamentRepository,
            TeamApplicationRepository applicationRepository,
            MatchRepository matchRepository
    ) {
        this.tournamentRepository = tournamentRepository;
        this.applicationRepository = applicationRepository;
        this.matchRepository = matchRepository;
    }

    @Transactional(readOnly = true)
    public List<Tournament> findAll() {
        return tournamentRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Tournament findById(Long id) {
        return getTournament(id);
    }

    public Tournament create(TournamentCreateRequest request) {
        Tournament tournament = new Tournament();
        tournament.setName(request.name());
        tournament.setTeamLimit(request.teamLimit());
        tournament.setStatus(request.status());

        return tournamentRepository.save(tournament);
    }

    public Tournament update(Long id, TournamentPatchRequest request) {
        Tournament tournament = getTournament(id);

        if (request.name() != null) {
            tournament.setName(request.name());
        }

        if (request.teamLimit() != null) {
            long approvedCount =
                    applicationRepository.countByTournamentIdAndStatus(
                            id,
                            ApplicationStatus.APPROVED
                    );

            if (request.teamLimit() < approvedCount) {
                throw new ResponseStatusException(
                        HttpStatus.CONFLICT,
                        "Team limit cannot be lower than the number "
                                + "of approved applications"
                );
            }

            tournament.setTeamLimit(request.teamLimit());
        }

        if (request.status() != null) {
            tournament.setStatus(request.status());
        }

        return tournamentRepository.save(tournament);
    }

    public void delete(Long id) {
        Tournament tournament = getTournament(id);

        matchRepository.deleteByTournamentId(id);
        applicationRepository.deleteByTournamentId(id);
        tournamentRepository.delete(tournament);
    }

    private Tournament getTournament(Long id) {
        return tournamentRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Tournament not found"
                ));
    }
}