package com.lowlystone.website.model;

public class Project {

    private Long id;
    private String name;
    private String description;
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

    public long getId(){
        return id;
    }

    public void setId(long id){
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
