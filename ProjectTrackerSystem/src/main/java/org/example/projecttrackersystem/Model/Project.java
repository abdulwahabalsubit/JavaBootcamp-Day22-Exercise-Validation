package org.example.projecttrackersystem.Model;


import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Project {
    @Size(min = 3, message = "the id should be grater than 3 digit")
    @NotNull(message = "the id for project not allow empty")
    private String id;
    @NotEmpty(message = "the title for project not allow empty")
    @Size(min = 9, message = "the title should be grater thane 9 digit")
    private String title;
    @NotEmpty(message = "the description for project not allow empty")
    @Size(min = 16, message = "the description should be grater than 16 digit")
    private String description;
    @NotEmpty(message = "the status for project not allow empty")
    @Pattern(regexp = "^(Not Started|Progress|Completed)$", message = "The status of project should be in (Not Start Progress Completed)")
    private String status = "Not Started";
    @NotEmpty(message = "the companyName for project not allow empty")
    @Size(min = 7, message = "the companyName should be grater than 7 digit")
    private String companyName;
}
