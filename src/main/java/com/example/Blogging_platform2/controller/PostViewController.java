package com.example.Blogging_platform2.controller;

import com.example.Blogging_platform2.dto.ApiResponse;
import com.example.Blogging_platform2.dto.PostViewDto;
import com.example.Blogging_platform2.model.PostView;
import com.example.Blogging_platform2.service.dev.PostViewService;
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
@RequestMapping("/api/views")
@io.swagger.v3.oas.annotations.tags.Tag(
        name = "Post View Management",
        description = "APIs for managing post views (creation, retrieval, deletion)"
)
public class PostViewController {

    private final PostViewService service;

    public PostViewController(PostViewService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new post view",
            description = "Creates a new view record for a post by a user"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Post view created successfully",
                    content = @Content(schema = @Schema(implementation = PostViewDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    public ResponseEntity<ApiResponse<PostViewDto>> createView(@RequestBody PostViewDto dto) {
        PostView view = new PostView();
        view.setPostId(dto.getPostId());
        view.setUserId(dto.getUserId());

        PostView createdView = service.createView(view);
        PostViewDto responseDto = convertToDto(createdView);

        return new ResponseEntity<>(
                ApiResponse.success("Post view created successfully", responseDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/post/{postId}")
    @Operation(
            summary = "Get views by post ID",
            description = "Retrieves all views for a specific post"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Post views retrieved successfully"
            )
    })
    public ResponseEntity<ApiResponse<List<PostViewDto>>> getViewsByPost(
            @Parameter(description = "ID of the post to retrieve views for")
            @PathVariable int postId) {
        List<PostView> views = service.getViewsByPost(postId);
        List<PostViewDto> viewDtos = views.stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success("Retrieved " + viewDtos.size() + " views", viewDtos)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get post view by ID",
            description = "Retrieves a post view by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Post view found",
                    content = @Content(schema = @Schema(implementation = PostViewDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Post view not found"
            )
    })
    public ResponseEntity<ApiResponse<PostViewDto>> getView(
            @Parameter(description = "ID of the post view to retrieve")
            @PathVariable int id) {
        PostView view = service.getView(id);
        if (view == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Post view with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Post view retrieved successfully", convertToDto(view))
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete post view",
            description = "Deletes a post view by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Post view deleted successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Post view not found"
            )
    })
    public ResponseEntity<ApiResponse<Void>> deleteView(
            @Parameter(description = "ID of the post view to delete")
            @PathVariable int id) {
        boolean deleted = service.deleteView(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Post view with ID " + id + " not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Post view deleted successfully"));
    }

    // Helper method
    private PostViewDto convertToDto(PostView view) {
        PostViewDto dto = new PostViewDto();
        dto.setId(view.getId());
        dto.setPostId(view.getPostId());
        dto.setUserId(view.getUserId());
        return dto;
    }
}
