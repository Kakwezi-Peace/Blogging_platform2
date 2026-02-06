package com.example.Blogging_platform2.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

@Schema(description = "Generic API response wrapper for all endpoints")
public class ApiResponse<T> {

    @Schema(description = "Status of the response (success or error)", example = "success")
    private String status;

    @Schema(description = "Message providing additional details about the response", example = "Operation completed successfully")
    private String message;

    @Schema(description = "Payload data returned by the API")
    private T data;

    @Schema(description = "Timestamp when the response was generated", example = "2026-02-06T16:57:00")
    private LocalDateTime timestamp;

    public ApiResponse() {
        this.timestamp = LocalDateTime.now();
    }

    public ApiResponse(String status, String message, T data) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.timestamp = LocalDateTime.now();
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>("success", message, data);
    }

    public static <T> ApiResponse<T> success(String message) {
        return new ApiResponse<>("success", message, null);
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>("error", message, null);
    }

    public static <T> ApiResponse<T> error(String message, T data) {
        return new ApiResponse<>("error", message, data);
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    @Schema(description = "Data Transfer Object representing an activity log entry")
    public static class ActivityLogDto {

        @Schema(description = "Identifier of the user who performed the action", example = "12")
        private Integer userId;

        @NotBlank(message = "Action cannot be empty")
        @Schema(description = "Action performed by the user", example = "CREATE_POST")
        private String action;

        @Schema(description = "Identifier of the target entity affected by the action", example = "101")
        private Integer targetId;

        @Schema(description = "Additional details about the action", example = "User created a new blog post titled 'Spring Boot Guide'")
        private String details;

        public void setCreatedAt(LocalDateTime createdAt) {

        }

        public void setId(Integer id) {

        }
    }
}
