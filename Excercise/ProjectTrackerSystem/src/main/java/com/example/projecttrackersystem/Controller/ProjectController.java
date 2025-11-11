package com.example.projecttrackersystem.Controller;

import Api.ApiResponse;
import com.example.projecttrackersystem.Model.Project;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/projects")
public class ProjectController {

    ArrayList<Project> projects = new ArrayList<>();

    @GetMapping("/get")
    public ResponseEntity<?> getProjects(){
        return ResponseEntity.status(HttpStatus.OK).body(projects);
    }

    @PostMapping("/add")
    public ResponseEntity<?> addProject(@RequestBody @Valid Project project, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }
        projects.add(project);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project add successfully"));
    }

    @PutMapping("/update/{index}")
    public ResponseEntity<?> updateProject(@PathVariable int index, @RequestBody @Valid Project project, Errors errors){
        if(errors.hasErrors()){
            String message = errors.getFieldError().getDefaultMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse(message));
        }
        projects.set(index,project);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project updated successfully"));
    }

    @DeleteMapping("/delete/{index}")
    public ResponseEntity<?> deleteProject(@PathVariable int index){
        projects.remove(index);
        return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("Project deleted successfully"));
    }

    @PutMapping("/update-status/{index}")
    public ResponseEntity<?> updateStatus(@PathVariable int index){
        Project p = projects.get(index);
        if(p.getStatus().equalsIgnoreCase("not started")){
            p.setStatus("In Progress");
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("project updated from (not started) to (in progress)"));
        } else if (p.getStatus().equalsIgnoreCase("in progress")) {
            p.setStatus("Completed");
            return ResponseEntity.status(HttpStatus.OK).body(new ApiResponse("project updated from (in progress) to (completed)"));
        } else {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("This project is already done!"));
        }
    }

    @GetMapping("/get-title/{title}")
    public ResponseEntity<?> searchByTitle(@PathVariable String title){
        ArrayList<Project> projectsWithTitle = new ArrayList<>();
        for(Project p : projects){
            if(p.getTitle().equalsIgnoreCase(title)){
                projectsWithTitle.add(p);
            }
        }
        if(projectsWithTitle.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No such title"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(projectsWithTitle);
    }

    @GetMapping("/get-company/{companyName}")
    public ResponseEntity<?> getAllOfCompany(@PathVariable String companyName){
        ArrayList<Project> projectsOfCompany = new ArrayList<>();
        for(Project p : projects){
            if(p.getCompanyName().equalsIgnoreCase(companyName)){
                projectsOfCompany.add(p);
            }
        }
        if(projectsOfCompany.isEmpty()){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponse("No such company"));
        }
        return ResponseEntity.status(HttpStatus.OK).body(projectsOfCompany);
    }


}
