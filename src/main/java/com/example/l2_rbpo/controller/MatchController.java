package com.example.l2_rbpo.controller;

import com.example.l2_rbpo.dto.MatchCreateRequest;
import com.example.l2_rbpo.dto.MatchPatchRequest;
import com.example.l2_rbpo.dto.MatchResponse;
import com.example.l2_rbpo.mapper.MatchMapper;
import com.example.l2_rbpo.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService matchService;
    private final MatchMapper matchMapper;

    public MatchController(MatchService matchService, MatchMapper matchMapper) {
        this.matchService = matchService;
        this.matchMapper = matchMapper;
    }

    @GetMapping
    public List<MatchResponse> findAll() {
        return matchService.findAll().stream()
                .map(matchMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public MatchResponse findById(@PathVariable Long id) {
        return matchMapper.toResponse(matchService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public MatchResponse create(@Valid @RequestBody MatchCreateRequest request) {
        return matchMapper.toResponse(matchService.create(request));
    }

    @PatchMapping("/{id}")
    public MatchResponse update(
            @PathVariable Long id,
            @Valid @RequestBody MatchPatchRequest request
    ) {
        return matchMapper.toResponse(matchService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        matchService.delete(id);
    }
}