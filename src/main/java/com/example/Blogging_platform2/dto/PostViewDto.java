package com.example.Blogging_platform2.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Data Transfer Object representing a post view event in the blogging platform")
public class PostViewDto {

    @Schema(description = "Unique identifier of the post view record", example = "2001")
    private Integer id;

    @NotNull(message = "Post ID is required")
    @Schema(description = "Identifier of the post that was viewed", example = "15")
    private Integer postId;

    @NotNull(message = "User ID is required")
    @Schema(description = "Identifier of the user who viewed the post", example = "7")
    private Integer userId;

    @NotNull(message = "ViewedAt timestamp is required")
    @Schema(description = "Timestamp when the post was viewed", example = "2026-02-06T16:30:00")
    private LocalDateTime viewedAt;
}
