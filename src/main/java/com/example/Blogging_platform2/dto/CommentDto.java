package com.example.Blogging_platform2.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data Transfer Object representing a comment on a blog post")
public class CommentDto {

    @Schema(description = "Unique identifier of the comment", example = "501")
    private int id;

    @NotNull(message = "Post ID is required")
    @Schema(description = "Identifier of the post the comment belongs to", example = "101")
    private int postId;

    @NotNull(message = "User ID is required")
    @Schema(description = "Identifier of the user who wrote the comment", example = "12")
    private int userId;

    @NotBlank(message = "Comment content cannot be empty")
    @Size(min = 1, max = 1000, message = "Comment must be between 1 and 1000 characters")
    @Schema(description = "Content of the comment", example = "This is a very insightful article!")
    private String content;

    @Schema(description = "Timestamp when the comment was created", example = "2026-02-06T16:45:00")
    private LocalDateTime createdAt;
}
