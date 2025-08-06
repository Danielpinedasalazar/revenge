package com.java.revenge.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CliqueDTO {

    @NotBlank(message = "fill name")
    private String name;

    @NotBlank(message = "fill description")
    private String description;

    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class RevengePlanDTO {
        @NotBlank(message = "title is required")
        private String title;

        @NotBlank(message = "description is required")
        private String description;

        @NotNull(message = "bullyId is required")
        @Positive(message = "bullyId must be positive")
        private Long bullyId;

        @NotNull(message = "datePlanned is required")
        private LocalDateTime datePlanned;
    }
}
