package com.example.l2_rbpo.controller;

import com.example.l2_rbpo.dto.TeamApplicationCreateRequest;
import com.example.l2_rbpo.dto.TeamApplicationPatchRequest;
import com.example.l2_rbpo.dto.TeamApplicationResponse;
import com.example.l2_rbpo.mapper.TeamApplicationMapper;
import com.example.l2_rbpo.service.TeamApplicationService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/team-applications")
public class TeamApplicationController {

    private final TeamApplicationService applicationService;
    private final TeamApplicationMapper applicationMapper;

    public TeamApplicationController(
            TeamApplicationService applicationService,
            TeamApplicationMapper applicationMapper
    ) {
        this.applicationService = applicationService;
        this.applicationMapper = applicationMapper;
    }

    @GetMapping
    public List<TeamApplicationResponse> findAll() {
        return applicationService.findAll().stream()
                .map(applicationMapper::toResponse)
                .toList();
    }

    @GetMapping("/{id}")
    public TeamApplicationResponse findById(@PathVariable Long id) {
        return applicationMapper.toResponse(applicationService.findById(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TeamApplicationResponse create(
            @Valid @RequestBody TeamApplicationCreateRequest request
    ) {
        return applicationMapper.toResponse(applicationService.create(request));
    }

    @PatchMapping("/{id}")
    public TeamApplicationResponse update(
            @PathVariable Long id,
            @Valid @RequestBody TeamApplicationPatchRequest request
    ) {
        return applicationMapper.toResponse(
                applicationService.update(id, request)
        );
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        applicationService.delete(id);
    }
}