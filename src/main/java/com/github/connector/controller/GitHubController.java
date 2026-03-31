package com.github.connector.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.github.connector.dto.IssueRequestDTO;
import com.github.connector.service.GitHubService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@Tag(name = "GitHub APIs", description = "Operations related to GitHub")
@RestController
@RequestMapping("/v1/api/github")
@RequiredArgsConstructor
public class GitHubController {

    private final GitHubService service;

    @GetMapping
    @Operation(summary = "Get repositories of a user")
    public ResponseEntity<?> getRepos(@RequestParam String username) {
        return service.getRepositories(username);
    }

    @PostMapping
    @Operation(summary = "Create issue in repository")
    public ResponseEntity<?> createIssue(@Valid @RequestBody IssueRequestDTO dto) {
        return service.createIssue(dto);
    }
}