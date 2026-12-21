package org.example.tracker.ProjectTrackerController;


import org.example.tracker.ApiResponse.ApiResponse;
import org.example.tracker.Model.ProjectTracker;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/company")
public class TrackerSystemcontroller {
    ArrayList<ProjectTracker> companies = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse createProject(@RequestBody ProjectTracker projectTracker) {
        ProjectTracker newProject = new ProjectTracker(projectTracker.getId(), projectTracker.getTitle(), company.getDescription(), company.getStatus(), company.getCompanyName());
        companies.add(newCompany);
        return new ApiResponse("company with: " + newCompany.getId() + " created successfully");
    }

    @GetMapping("/companies")
    public ArrayList<Company> displayAllCompanies() {

        return companies;
    }

    @PutMapping("/update/{id}")
    public ApiResponse updateCompany(@RequestBody ProjectTracker projectTracker, @PathVariable String id) {

        for (Company updateCompany : companies) {
            if (updateCompany.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                updateCompany.setTitle(company.getTitle());
                updateCompany.setDescription(company.getDescription());
                updateCompany.setStatus(company.getStatus());
                updateCompany.setCompanyName(company.getCompanyName());
                return new ApiResponse("company with id: " + id + " updated successfully");
            }
        }
        return new ApiResponse("company with id: " + id + " not exist");
    }

    @DeleteMapping("/delete/{id}")
    public ApiResponse deleteCompany(@PathVariable String id) {
        for (Company deleteCompany : companies) {
            if (deleteCompany.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                companies.remove(deleteCompany);
                return new ApiResponse("company with id: " + id + " deleted successfully");
            }
        }
        return new ApiResponse("company with: " + id + " not exist");
    }

    @PutMapping("/change-status/{id}")
    public ApiResponse changeCompanyStatus(@RequestBodyProjectTracker projectTracker, @PathVariable String id) {
        for (Company changeCompanyStatus : companies) {
            if (changeCompanyStatus.getId().toLowerCase().equalsIgnoreCase(id.toLowerCase())) {
                changeCompanyStatus.setStatus(company.getStatus());
                return new ApiResponse("company status with id: " + id + " changed successfully");
            }
        }
        return new ApiResponse("company with id: " + id + " not exist");
    }

    @GetMapping("/findproject/{title}")
    public ArrayList<Company> findProjectByTitle(@PathVariable String title) {
        ArrayList<Company> companiesTitle = new ArrayList<>();
        for (Company company : companies) {
            if (company.getTitle().toLowerCase().contains(title.toLowerCase())) {
                companiesTitle.add(company);
            }
        }
        return companiesTitle;
    }

    @GetMapping("/findcompanyname/{companyname}")
    public ArrayList<Company> findProjectByCompanyName(@PathVariable String companyname) {
        ArrayList<Company> companiesName = new ArrayList<>();
        for (Company company : companies) {
            if (company.getCompanyName().toLowerCase().contains(companyname.toLowerCase())) {
                companiesName.add(company);
            }
        }
        return companiesName;
    }

}
