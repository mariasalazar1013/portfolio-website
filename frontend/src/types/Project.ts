// typescript interface so it knows shape of data
export interface Project {
    id?: number;
    title: string;
    description: string;
    technologies: string;
    githubUrl: string;
    imageUrl: string;
}