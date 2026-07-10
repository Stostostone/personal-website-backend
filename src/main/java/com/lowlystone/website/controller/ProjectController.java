package com.lowlystone.website.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lowlystone.website.model.Project;

import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    @GetMapping
    public List<Project> getProjects(){
        return List.of(
                new Project(
                    1L,
                    "TodoList",
                    "A desktop Todo application",
                    "Java, JavaFX"
                ),
                new Project(
                        2L,
                        "Personal Website",
                        "My personal website",
                        "Vue, Spring Boot"
                )
        );
    }

}
