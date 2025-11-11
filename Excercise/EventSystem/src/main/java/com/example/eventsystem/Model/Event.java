package com.example.eventsystem.Model;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class Event {
    @NotEmpty(message = "id can't be empty")
    @Size(min = 3, message = "id should be longer than 2")
    private String id;

    @NotEmpty(message = "description can't be empty")
    @Size(min = 16, message = "Description should be longer than 15")
    private String description;

    @NotNull
    @Positive
    @Min(value = 26 , message = "capacity should be more than 25")
    private int capacity;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime startDate;
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime endDate;
}
