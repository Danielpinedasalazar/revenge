package com.java.revenge.dto;

import com.java.revenge.enums.Success;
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
public class RevengePlanDTO {
    private Long      id;
    private Boolean   isExecuted;
    private Success successLevel;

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

