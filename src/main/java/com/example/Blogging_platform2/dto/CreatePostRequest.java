package com.example.Blogging_platform2.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Schema(description = "Request object for creating a new blog post")
public class CreatePostRequest {

    @Schema(description = "Identifier of the user creating the post", example = "5")
    private Integer userId;

    @Schema(description = "Title of the blog post", example = "Getting Started with Spring Boot")
    private String title;

    @Schema(description = "Content of the blog post", example = "Spring Boot makes it easy to create stand-alone, production-grade applications...")
    private String content;
}
