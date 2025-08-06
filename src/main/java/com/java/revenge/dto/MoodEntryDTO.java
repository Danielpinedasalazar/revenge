package com.java.revenge.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MoodEntryDTO {
    @NotNull
    private LocalDate date;
    @Min(1)
    @Max(10)
    private int moodLevel;
    @Size(max = 1000)
    private String note;
}
