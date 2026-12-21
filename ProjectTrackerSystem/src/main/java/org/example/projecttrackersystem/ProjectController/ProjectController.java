package org.example.projecttrackersystem.ProjectController;


import jakarta.validation.Valid;
import org.example.projecttrackersystem.ApiResponse.ApiResponse;
import org.example.projecttrackersystem.Model.Project;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public ResponseEntity<?> createProject(@RequestBody @Valid Project project, Errors errors) {
        Project newProject = new Project(project.getId(), project.getTitle(), project.getDescription(), project.getStatus(), project.getCompanyName());
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        projects.add(newProject);
        return ResponseEntity.status(200).body(new ApiResponse("project with id: " + newProject.getId() + " added successfully."));
    }

    @GetMapping("/get-all-projects")
    public ResponseEntity<?> displayAllProjects() {
        if (projects.size() > 1) return ResponseEntity.status(200).body(projects);
        else return ResponseEntity.status(400).body(new ApiResponse("there is no projects"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateProject(@RequestBody @Valid Project project, @PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        for (Project updateProject : projects) {
            if (updateProject.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                updateProject.setTitle(updateProject.getTitle());
                updateProject.setDescription(project.getDescription());
                updateProject.setCompanyName(project.getCompanyName());
                return ResponseEntity.status(200).body(new ApiResponse("project with id: " + id + " updated successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project with id: " + id + " not exist"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteProject(@PathVariable String id) {
        for (Project deleteCompany : projects) {
            if (deleteCompany.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                projects.remove(deleteCompany);
                return ResponseEntity.status(200).body(new ApiResponse("project with id: " + id + " deleted successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project with: " + id + " not exist"));
    }

    @PutMapping("/change-status/{id}")
    public ResponseEntity<?> changeProjectStatus(@PathVariable String id, Errors errors) {
        if (errors.hasErrors()) {
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(400).body(new ApiResponse(message));
        }
        for (Project changeCompanyStatus : projects) {
            if (changeCompanyStatus.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                if (changeCompanyStatus.getStatus().equals("Not Started")) changeCompanyStatus.setStatus("Progress");
                else if (changeCompanyStatus.getStatus().equals("Progress")) changeCompanyStatus.setStatus("Completed");
                return ResponseEntity.status(200).body(new ApiResponse("project status with id: " + id + " changed successfully"));
            }
        }
        return ResponseEntity.status(400).body(new ApiResponse("project with id: " + id + " not exist"));
    }

    @GetMapping("/find-project/{title}")
    public ResponseEntity<?> findProjectByTitle(@PathVariable String title) {
        ArrayList<Project> projectsTitle = new ArrayList<>();
        for (Project project : projects) {
            if (project.getTitle().toLowerCase().contains(title.toLowerCase())) {
                projectsTitle.add(project);
            }

        }
        return ResponseEntity.status(200).body(projectsTitle);
    }

    @GetMapping("/find-project-by-companyname/{companyname}")
    public ResponseEntity<?> findProjectByCompanyName(@PathVariable String companyname) {
        ArrayList<Project> projectssName = new ArrayList<>();
        for (Project project : projects) {
            if (project.getCompanyName().toLowerCase().contains(companyname.toLowerCase())) {
                projectssName.add(project);
            }
        }
        return ResponseEntity.status(200).body(projectssName);
    }

}
