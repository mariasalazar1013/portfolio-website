package com.maria.portfolio_backend;

import com.maria.portfolio_backend.model.Project;
import com.maria.portfolio_backend.repository.ProjectRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner initDatabase(ProjectRepository repository){
        return args -> {
            // Add sample projects
            repository.save(new Project(
                "Portfolio Website",
                "A full-stack portfolio website built with Spring Boot and TypeScript",
                "Java, Spring Boot, TypeScript, H2 Database",
                "https://github.com/mariasalazar1013/portfolio-website",
                "https://via.placeholder.com/400x300"
            ));

            repository.save(new Project(
                "E-Commerce App (test project)",
                "An online shopping platform with user authentication and payment integration",
                "React, Node.js, MongoDB, Stripe API",
                "https://github.com/yourusername/ecommerce-app",
                "https://via.placeholder.com/400x300"
            ));

            repository.save(new Project(
                "Weather Dashboard (test project)",
                "Real-time weather dashboard using external API and data visualization",
                "JavaScript, Chart.js, OpenWeather API, CSS",
                "https://github.com/yourusername/weather-dashboard",
                "https://via.placeholder.com/400x300"
            ));

            System.out.println("✅ Sample projects added to database!");
        };
    }
}
