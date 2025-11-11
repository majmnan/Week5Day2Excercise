package com.example.projecttrackersystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import jakarta.validation.groups.Default;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NonNull;

@Data
@AllArgsConstructor
public class Project {

    @NotEmpty(message = "id should not be empty")
    @Size(min = 3, message = "id should be taller than 2 characters")
    private String id;

    @NotEmpty@NotEmpty(message = "title should not be empty")
    @Size(min = 9, message = "title should be taller than 8 characters")
    private String title;

    @NotEmpty(message = "description should not be empty")
    @Size(min = 16, message = "description should be taller than 15 characters")
    private String description;

    @NotEmpty(message = "status should not be empty")
    @Pattern(regexp = "(?i)(Not started|in progress|completed)" , message = "status should be not started, in progress or completed")
    private String status;

    @NotEmpty(message = "company name should not be empty")
    @Size(min = 7, message = "Company name should be taller than 6 charcters")
    private String companyName;
}
