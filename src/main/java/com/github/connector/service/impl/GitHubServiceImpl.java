package com.github.connector.service.impl;

import com.github.connector.dto.IssueRequestDTO;
import com.github.connector.service.GitHubService;
import com.github.connector.util.ApiResponse;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class GitHubServiceImpl implements GitHubService {

    private final RestTemplate restTemplate;

    @Value("${github.token}")
    private String token;

    private HttpHeaders headers() {
        HttpHeaders headers = new HttpHeaders();
        headers.setBearerAuth(token);
        headers.setContentType(MediaType.APPLICATION_JSON);
        return headers;
    }

    public ResponseEntity<?> getRepositories(String username) {
        String url = "https://api.github.com/users/" + username + "/repos";
        Object body = restTemplate.exchange(url, HttpMethod.GET, new HttpEntity<>(headers()), Object.class).getBody();
        
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .success(true)
                        .message("Repositories fetched successfully")
                        .data(body)
                        .build()
        );
    }

    public ResponseEntity<?> createIssue(IssueRequestDTO request) {
        String url = "https://api.github.com/repos/" + request.getOwner() + "/" + request.getRepo() + "/issues";

        Map<String, String> body = new HashMap<>();
        body.put("title", request.getTitle());
        body.put("body", request.getBody());

        restTemplate.postForEntity(url, new HttpEntity<>(body, headers()), Object.class).getBody();
        
        return ResponseEntity.ok(
                ApiResponse.builder()
                        .success(true)
                        .message("Issue created successfully")
                        .data(null)
                        .build()
        );
    }
}