package com.example.Blogging_platform2.controller;

import com.example.Blogging_platform2.dto.ApiResponse;
import com.example.Blogging_platform2.dto.TagDto;
import com.example.Blogging_platform2.model.Tag;
import com.example.Blogging_platform2.service.dev.TagService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponses;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tags")
@io.swagger.v3.oas.annotations.tags.Tag(name = "Tag Management", description = "APIs for managing tags (creation, retrieval, updates, deletion)")
public class TagController {

    private final TagService service;

    public TagController(TagService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new tag",
            description = "Creates a new tag with the provided name"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Tag created successfully",
                    content = @Content(schema = @Schema(implementation = TagDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    public ResponseEntity<ApiResponse<TagDto>> createTag(
            @Valid @RequestBody TagDto dto) {
        Tag tag = new Tag();
        tag.setName(dto.getName());
        Tag createdTag = service.createTag(tag);

        TagDto responseDto = convertToDto(createdTag);
        return new ResponseEntity<>(
                ApiResponse.success("Tag created successfully", responseDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    @Operation(
            summary = "Get all tags",
            description = "Retrieves a list of all tags"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Tags retrieved successfully"
            )
    })
    public ResponseEntity<ApiResponse<List<TagDto>>> getAllTags() {
        List<Tag> tags = service.getAllTags();
        List<TagDto> tagDtos = tags.stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success("Retrieved " + tagDtos.size() + " tags", tagDtos)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get tag by ID",
            description = "Retrieves a tag by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Tag found",
                    content = @Content(schema = @Schema(implementation = TagDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Tag not found"
            )
    })
    public ResponseEntity<ApiResponse<TagDto>> getTag(
            @Parameter(description = "ID of the tag to retrieve")
            @PathVariable int id) {
        Tag tag = service.getTag(id);
        if (tag == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Tag with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Tag retrieved successfully", convertToDto(tag))
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete tag",
            description = "Deletes a tag by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Tag deleted successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Tag not found"
            )
    })
    public ResponseEntity<ApiResponse<Void>> deleteTag(
            @Parameter(description = "ID of the tag to delete")
            @PathVariable int id) {
        boolean deleted = service.deleteTag(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Tag with ID " + id + " not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Tag deleted successfully"));
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update tag",
            description = "Updates the name of a tag by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Tag updated successfully",
                    content = @Content(schema = @Schema(implementation = TagDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Tag not found"
            )
    })
    public ResponseEntity<ApiResponse<TagDto>> updateTag(
            @Parameter(description = "ID of the tag to update")
            @PathVariable int id,
            @RequestBody Tag tag) {
        Tag updatedTag = service.updateTag(id, tag.getName());
        if (updatedTag == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Tag with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Tag updated successfully", convertToDto(updatedTag))
        );
    }

    // Helper method
    private TagDto convertToDto(Tag tag) {
        TagDto dto = new TagDto();
        dto.setId(tag.getId());
        dto.setName(tag.getName());
        return dto;
    }
}
