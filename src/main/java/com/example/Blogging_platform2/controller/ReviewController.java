package com.example.Blogging_platform2.controller;

import com.example.Blogging_platform2.dto.ApiResponse;
import com.example.Blogging_platform2.dto.ReviewDto;
import com.example.Blogging_platform2.model.Review;
import com.example.Blogging_platform2.service.dev.ReviewService;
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
@RequestMapping("/api/reviews")
@io.swagger.v3.oas.annotations.tags.Tag(
        name = "Review Management",
        description = "APIs for managing reviews (creation, retrieval, update, deletion)"
)
public class ReviewController {

    private final ReviewService service;

    public ReviewController(ReviewService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new review",
            description = "Creates a new review for a post by a user"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Review created successfully",
                    content = @Content(schema = @Schema(implementation = ReviewDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    public ResponseEntity<ApiResponse<ReviewDto>> createReview(@RequestBody ReviewDto dto) {
        Review review = new Review();
        review.setPostId(dto.getPostId());
        review.setUserId(dto.getUserId());
        review.setRating(dto.getRating());
        review.setComment(dto.getComment());

        Review createdReview = service.createReview(review);
        ReviewDto responseDto = convertToDto(createdReview);

        return new ResponseEntity<>(
                ApiResponse.success("Review created successfully", responseDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping("/post/{postId}")
    @Operation(
            summary = "Get reviews by post ID",
            description = "Retrieves all reviews for a specific post"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Reviews retrieved successfully"
            )
    })
    public ResponseEntity<ApiResponse<List<ReviewDto>>> getReviewsByPost(
            @Parameter(description = "ID of the post to retrieve reviews for")
            @PathVariable int postId) {
        List<Review> reviews = service.getReviewsByPost(postId);
        List<ReviewDto> reviewDtos = reviews.stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success("Retrieved " + reviewDtos.size() + " reviews", reviewDtos)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get review by ID",
            description = "Retrieves a review by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Review found",
                    content = @Content(schema = @Schema(implementation = ReviewDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Review not found"
            )
    })
    public ResponseEntity<ApiResponse<ReviewDto>> getReview(
            @Parameter(description = "ID of the review to retrieve")
            @PathVariable int id) {
        Review review = service.getReview(id);
        if (review == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Review with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Review retrieved successfully", convertToDto(review))
        );
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update review",
            description = "Updates an existing review by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Review updated successfully",
                    content = @Content(schema = @Schema(implementation = ReviewDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Review not found"
            )
    })
    public ResponseEntity<ApiResponse<ReviewDto>> updateReview(
            @Parameter(description = "ID of the review to update")
            @PathVariable int id,
            @RequestBody ReviewDto dto) {
        Review updatedReview = service.updateReview(id, dto.getRating(), dto.getComment());
        if (updatedReview == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Review with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Review updated successfully", convertToDto(updatedReview))
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete review",
            description = "Deletes a review by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Review deleted successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Review not found"
            )
    })
    public ResponseEntity<ApiResponse<Void>> deleteReview(
            @Parameter(description = "ID of the review to delete")
            @PathVariable int id) {
        boolean deleted = service.deleteReview(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Review with ID " + id + " not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Review deleted successfully"));
    }

    // Helper method
    private ReviewDto convertToDto(Review review) {
        ReviewDto dto = new ReviewDto();
        dto.setUserId(review.getId());
        dto.setPostId(review.getPostId());
        dto.setUserId(review.getUserId());
        dto.setRating(review.getRating());
        dto.setComment(review.getComment());
        return dto;
    }
}
