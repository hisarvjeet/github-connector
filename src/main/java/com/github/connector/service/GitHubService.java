package com.github.connector.service;

import org.springframework.http.ResponseEntity;

import com.github.connector.dto.IssueRequestDTO;

public interface GitHubService {
	ResponseEntity<?> getRepositories(String username);
	ResponseEntity<?> createIssue(IssueRequestDTO request);
}