# Portfolio Website

Full-stack portfolio website showcasing my software projects.

## Tech Stack

### Backend
- Java 21
- Spring Boot 3.5.6
- Maven
- H2 Database (development)
- JPA/Hibernate

### Frontend
- TypeScript
- Vite
- Vanilla JavaScript
- CSS3

## Project Structure
```
portfolio-website/
├── backend/          # Spring Boot REST API
└── frontend/         # TypeScript UI
```

## Running Locally

### Prerequisites
- Java 17+
- Node.js 18+
- npm

### Backend
```bash
cd backend
./mvnw spring-boot:run
```
Runs on: http://localhost:8080

### Frontend
```bash
cd frontend
npm install
npm run dev
```
Runs on: http://localhost:5173

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/projects` | Get all projects |
| GET | `/api/projects/{id}` | Get project by ID |
| POST | `/api/projects` | Create new project |
| PUT | `/api/projects/{id}` | Update project |
| DELETE | `/api/projects/{id}` | Delete project |

## Author

Maria Salazar
- GitHub: [@mariasalazar1225](https://github.com/mariasalazar1225)

## 📝 License

MIT License