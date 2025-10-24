package com.maria.portfolio_backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "projects")

public class Project {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(length = 1000)
    private String description;

    private String technologies;

    private String githubUrl;

    private String imageUrl;

    // Constructor
    public Project() {}

    public Project(String title, String description, String technologies, String githubUrl, String imageUrl){
        this.title = title;
        this.description = description;
        this.technologies = technologies;
        this.githubUrl = githubUrl;
        this.imageUrl = imageUrl;
    }

    // Get and Set
    public Long getId() {
        return id;
    }

    public void setId(Long id){
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title){
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public  void setDescription(String description){
        this.description = description;
    }

    public String getTechnologies(){
        return technologies;
    }

    public void setTechnologies(String technologies){
        this.technologies = technologies;
    }

    public String getGithubUrl(){
        return githubUrl;
    }

    public void setGithubUrl(String githubUrl){
        this.githubUrl = githubUrl;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }
    
}
