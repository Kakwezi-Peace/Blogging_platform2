package com.example.Blogging_platform2.controller;

import com.example.Blogging_platform2.dto.ApiResponse;
import com.example.Blogging_platform2.model.ActivityLog;
import com.example.Blogging_platform2.service.dev.ActivityLogService;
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
@RequestMapping("/api/logs")
@io.swagger.v3.oas.annotations.tags.Tag(
        name = "Activity Log Management",
        description = "APIs for managing activity logs (creation, retrieval, deletion)"
)
public class ActivityLogController {

    private final ActivityLogService service;

    public ActivityLogController(ActivityLogService service) {
        this.service = service;
    }

    @PostMapping
    @Operation(
            summary = "Create a new activity log",
            description = "Creates a new activity log entry for a user action"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "201",
                    description = "Activity log created successfully",
                    content = @Content(schema = @Schema(implementation = ApiResponse.ActivityLogDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "400",
                    description = "Invalid input data"
            )
    })
    public ResponseEntity<ApiResponse<ApiResponse.ActivityLogDto>> createLog(@RequestBody ApiResponse.ActivityLogDto dto) {
        ActivityLog log = new ActivityLog();
        log.setUserId(dto.getUserId());
        log.setAction(dto.getAction());
        log.setTargetId(dto.getTargetId());
        log.setDetails(dto.getDetails());

        ActivityLog createdLog = service.createLog(log);
        ApiResponse.ActivityLogDto responseDto = convertToDto(createdLog);

        return new ResponseEntity<>(
                ApiResponse.success("Activity log created successfully", responseDto),
                HttpStatus.CREATED
        );
    }

    @GetMapping
    @Operation(
            summary = "Get all activity logs",
            description = "Retrieves all activity logs"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Activity logs retrieved successfully"
            )
    })
    public ResponseEntity<ApiResponse<List<ApiResponse.ActivityLogDto>>> getAllLogs() {
        List<ActivityLog> logs = service.getAllLogs();
        List<ApiResponse.ActivityLogDto> logDtos = logs.stream()
                .map(this::convertToDto)
                .toList();

        return ResponseEntity.ok(
                ApiResponse.success("Retrieved " + logDtos.size() + " logs", logDtos)
        );
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get activity log by ID",
            description = "Retrieves an activity log by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Activity log found",
                    content = @Content(schema = @Schema(implementation = ApiResponse.ActivityLogDto.class))
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Activity log not found"
            )
    })
    public ResponseEntity<ApiResponse<ApiResponse.ActivityLogDto>> getLog(
            @Parameter(description = "ID of the activity log to retrieve")
            @PathVariable int id) {
        ActivityLog log = service.getLog(id);
        if (log == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Activity log with ID " + id + " not found"));
        }
        return ResponseEntity.ok(
                ApiResponse.success("Activity log retrieved successfully", convertToDto(log))
        );
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete activity log",
            description = "Deletes an activity log by its ID"
    )
    @ApiResponses({
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "200",
                    description = "Activity log deleted successfully"
            ),
            @io.swagger.v3.oas.annotations.responses.ApiResponse(
                    responseCode = "404",
                    description = "Activity log not found"
            )
    })
    public ResponseEntity<ApiResponse<Void>> deleteLog(
            @Parameter(description = "ID of the activity log to delete")
            @PathVariable int id) {
        boolean deleted = service.deleteLog(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Activity log with ID " + id + " not found"));
        }
        return ResponseEntity.ok(ApiResponse.success("Activity log deleted successfully"));
    }

    // Helper method
    private ApiResponse.ActivityLogDto convertToDto(ActivityLog log) {
        ApiResponse.ActivityLogDto dto = new ApiResponse.ActivityLogDto();
        dto.setId(log.getId());
        dto.setUserId(log.getUserId());
        dto.setAction(log.getAction());
        dto.setTargetId(log.getTargetId());
        dto.setDetails(log.getDetails());
        dto.setCreatedAt(log.getCreatedAt()); // correct mapping
        return dto;
    }
}
