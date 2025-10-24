// handles communication with spring boot backend
import type { Project } from '../types/Project';

const API_BASE_URL = 'http://localhost:8080/api';

export class ProjectService{
    async getAllProjects(): Promise<Project[]> {
        try {
            const response = await fetch(`${API_BASE_URL}/projects`);
            if (!response.ok){
                throw new Error('Failed to fetch projects');
            }
            return await response.json();
        } catch (error){
            console.error('Error fetching projects:', error);
            return [];
        }
    }

    async getProjectById(id: number): Promise<Project | null> {
        try {
            const response = await fetch(`${API_BASE_URL}/projects/${id}`);
            if (!response.ok){
                return null;
            }
            return await response.json();
        } catch (error) {
            console.error('Error fetching project:', error);
            return null;
        }
    }
}