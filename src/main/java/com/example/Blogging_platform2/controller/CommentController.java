package com.example.Blogging_platform2.controller;

import com.example.Blogging_platform2.dto.ApiResponse;
import com.example.Blogging_platform2.dto.CommentDto;
import com.example.Blogging_platform2.model.Comment;
import com.example.Blogging_platform2.service.dev.CommentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@io.swagger.v3.oas.annotations.tags.Tag(
        name = "Comment Management",
        description = "APIs for managing comments (creation, retrieval, deletion)"
)
public class CommentController {

    private final CommentService service;

    public CommentController(CommentService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new comment",
            description = "Creates a new comment for a post by a user"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Comment created successfully",
                    content = @Content(schema = @Schema(implementation = CommentDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    public ResponseEntity<ApiResponse<CommentDto>> createComment(@RequestBody CommentDto dto) {
        Comment comment = new Comment();
        comment.setPostId(dto.getPostId());
        comment.setUserId(dto.getUserId());
        comment.setContent(dto.getContent());

        Comment createdComment = service.createComment(comment);
        CommentDto responseDto = convertToDto(createdComment);

        return new ResponseEntity<>(
                ApiResponse.success("Comment created successfully", responseDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/post/{postId}")
    @Operation(
            summary = "Get comments by post ID",
            description = "Retrieves all comments for a specific post"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Comments retrieved successfully"
            )
    })
    public ResponseEntity<ApiResponse<List<CommentDto>>> getCommentsByPost(
            @Parameter(description = "ID of the post to retrieve comments for")
            @PathVariable int postId) {
        List<Comment> comments = service.getCommentsByPost(postId);
        List<CommentDto> commentDtos = comments.stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success("Retrieved " + commentDtos.size() + " comments", commentDtos)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get comment by ID",
            description = "Retrieves a comment by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Comment found",
                    content = @Content(schema = @Schema(implementation = CommentDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Comment not found"
            )
    })
    public ResponseEntity<ApiResponse<CommentDto>> getComment(
            @Parameter(description = "ID of the comment to retrieve")
            @PathVariable int id) {
        Comment comment = service.getComment(id);
        if (comment == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Comment with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Comment retrieved successfully", convertToDto(comment))
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete comment",
            description = "Deletes a comment by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Comment deleted successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Comment not found"
            )
    })
    public ResponseEntity<ApiResponse<Void>> deleteComment(
            @Parameter(description = "ID of the comment to delete")
            @PathVariable int id) {
        boolean deleted = service.deleteComment(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Comment with ID " + id + " not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Comment deleted successfully"));
    }

    // Helper method
    private CommentDto convertToDto(Comment comment) {
        CommentDto dto = new CommentDto();
        dto.setId(comment.getId());
        dto.setPostId(comment.getPostId());
        dto.setUserId(comment.getUserId());
        dto.setContent(comment.getContent());
        return dto;
    }
}
