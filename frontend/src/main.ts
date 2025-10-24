import './style.css'
import { ProjectService } from './services/ProjectService';
import type { Project } from './types/Project';

const projectService = new ProjectService();

async function displayProjects() {
  const container = document.getElementById('projects-container');
  const loading = document.getElementById('loading');

  if(!container) return;

  try{
    // Fetch projects from API
    const projects = await projectService.getAllProjects();

    // Remove loading message
    if (loading) {
      loading.remove();
    }

    // Check for projects
    if (projects.length === 0) {
      container.innerHTML = '<p id="error">No projects found. Make sure your backend is running!</p>';
      return;
    }

    // Create HTML for each project
    container.innerHTML = projects.map(project => createProjectCard(project)).join('');

  } catch (error) {
    console.error('Error displaying projects:', error);
    if (loading) {
      loading.remove();
    }
    container.innerHTML = '<p id="error">Failed to load projects. Please check your backend connection.</p>';

  }
}

function createProjectCard(project: Project): string {
  // split technologies by comma and create tags
  const technologies = project.technologies
    .split(',')
    .map(tech => tech.trim())
    .map(tech => `<span class="tech-tag">${tech}</span>`)
    .join('');
  
  return `
    <div class="project-card">
      <img src="${project.imageUrl}" alt="${project.title}">
      <h3>${project.title}</h3>
      <p>${project.description}</p>
      <div class="project-technologies">
        ${technologies}
      </div>
      <a href="${project.githubUrl}" target="_blank" class="project-link">
        View on GitHub
      </a>
    </div>
  `;
}

// Load projects when page loads
displayProjects();