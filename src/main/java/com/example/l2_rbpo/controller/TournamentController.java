package com.example.l2_rbpo.controller;

import com.example.l2_rbpo.dto.TournamentCreateRequest;
import com.example.l2_rbpo.dto.TournamentPatchRequest;
import com.example.l2_rbpo.dto.TournamentResponse;
import com.example.l2_rbpo.mapper.TournamentMapper;
import com.example.l2_rbpo.service.TournamentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tournaments")
public class TournamentController {

    private final TournamentService tournamentService;
    private final TournamentMapper tournamentMapper;

    public TournamentController(
            TournamentService tournamentService,
            TournamentMapper tournamentMapper
    ) {
        this.tournamentService = tournamentService;
        this.tournamentMapper = tournamentMapper;
    }

    @GetMapping
    public List<TournamentResponse> findAll() {
        return tournamentService.findAll().stream()
                .map(tournamentMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public TournamentResponse findById(@PathVariable Long id) {
        return tournamentMapper.toResponse(tournamentService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TournamentResponse create(
            @Valid @RequestBody TournamentCreateRequest request
    ) {
        return tournamentMapper.toResponse(tournamentService.create(request));
    }

    @PatchMapping("/{id}")
    public TournamentResponse update(
            @PathVariable Long id,
            @Valid @RequestBody TournamentPatchRequest request
    ) {
        return tournamentMapper.toResponse(
                tournamentService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        tournamentService.delete(id);
    }
}