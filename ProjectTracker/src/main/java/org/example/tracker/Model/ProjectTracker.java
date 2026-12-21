package org.example.tracker.Model;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ProjectTracker {
    @Min(3)
    @NotNull
    private String id;
    @NotEmpty
    @Min(9)
    private String title;
    @NotEmpty
    @Min(16)
    private String description;
    @NotEmpty
    @Pattern(regexp = "^(Not Start|Progress|Completed)$", message = "The status of project should be in (Not Start Progress Completed)")
    private String status;
    @NotEmpty
    @Min(7)
    private String companyName;
}
