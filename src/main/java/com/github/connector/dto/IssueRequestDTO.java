package com.github.connector.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class IssueRequestDTO {
    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9-]+$")
    private String owner;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9-_.]+$")
    private String repo;

    @NotBlank
    private String title;

    private String body;
}