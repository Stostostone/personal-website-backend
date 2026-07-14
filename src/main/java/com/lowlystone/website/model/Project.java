package com.lowlystone.website.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class Project {

    private Long id;
    @NotBlank(message = "Project name cannot be blank")
    @Size(
            max = 100,
            message = "Project name cannot exceed 100 characters"
    )
    private String name;
    @NotBlank(message = "Description cannot be blank")
    @Size(
            max = 500,
            message = "Description cannot exceed 50 characters"
    )
    private String description;
    @NotBlank(message = "Technology cannot be blank")
    @Size(
            max = 200,
            message = "Technology cannot exceed 200 characters"
    )
    private String technology;

    public Project(){

    }
    public Project(
            Long id,
            String name,
            String description,
            String technology
    ) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.technology = technology;
    }

    public Long getId(){
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public String getTechnology(){
        return technology;
    }

    public void setTechnology(String technology){
        this.technology = technology;
    }
}
