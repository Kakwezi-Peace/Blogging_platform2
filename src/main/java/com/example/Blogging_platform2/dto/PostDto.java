package com.example.Blogging_platform2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data Transfer Object representing a blog post in the platform")
public class PostDto {

    @Schema(description = "Unique identifier of the post", example = "101")
    private int id;

    @NotNull(message = "User ID is required")
    @Schema(description = "Identifier of the user who created the post", example = "5")
    private Integer userId;

    @NotBlank(message = "Title cannot be empty")
    @Schema(description = "Title of the blog post", example = "Understanding Spring Boot DTOs")
    private String title;

    @NotBlank(message = "Content cannot be empty")
    @Schema(description = "Main content of the blog post", example = "This article explains how to use DTOs effectively in Spring Boot applications...")
    private String content;

    @Schema(description = "Timestamp when the post was created", example = "2026-02-06T16:30:00")
    private LocalDateTime createdAt;

    @Schema(description = "Timestamp when the post was last updated", example = "2026-02-06T17:00:00")
    private LocalDateTime updatedAt;
}
