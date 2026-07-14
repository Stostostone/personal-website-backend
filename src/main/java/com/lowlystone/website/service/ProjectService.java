package com.lowlystone.website.service;

import  com.lowlystone.website.model.Project;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
@Service
public class ProjectService {

    private long nextId = 3L;

    private final List<Project> projects = new ArrayList<> (
            List.of(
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
            )
    );

    public Project addProject(Project project) {
        project.setId(nextId++);
        projects.add(project);

        return project;
    };

    public List<Project> getAllProjects() {
        return List.copyOf(projects);
    }

    public Optional<Project> getProjectById(Long id) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                return Optional.of(project);
            }
        }

        return Optional.empty();
    }

    public Optional<Project> updateProject(
            Long id,
            Project updateProject
    ) {
        for (Project project : projects) {
            if (project.getId().equals(id)) {
                project.setName(updateProject.getName());
                project.setDescription(updateProject.getDescription());
                project.setTechnology(updateProject.getTechnology());
            }

            return Optional.of(project);
        }
        return Optional.empty();
    }

    public boolean deleteProject(Long id) {
        for (int i = 0; i < projects.size(); i++) {  //不用增强型防止触发并发修改异常
            Project project = projects.get(i);

            if (project.getId().equals(id)) {
                projects.remove(i);
                return true;
            }
        }
        return false;
    }
}
