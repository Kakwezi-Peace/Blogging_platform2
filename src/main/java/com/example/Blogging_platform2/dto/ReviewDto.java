package com.example.Blogging_platform2.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data Transfer Object representing a review for a blog post")
public class ReviewDto {

    @NotNull(message = "Post ID is required")
    @Schema(description = "Identifier of the post being reviewed", example = "10")
    private Integer postId;

    @NotNull(message = "User ID is required")
    @Schema(description = "Identifier of the user who wrote the review", example = "5")
    private Integer userId;

    @Min(value = 1, message = "Rating must be at least 1")
    @Max(value = 5, message = "Rating must be at most 5")
    @Schema(description = "Rating given to the post (1 to 5)", example = "4")
    private Integer rating;

    @NotBlank(message = "Comment cannot be empty")
    @Schema(description = "Textual comment provided by the user", example = "Great post! Very insightful.")
    private String comment;
}
