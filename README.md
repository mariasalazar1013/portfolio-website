# Portfolio Website

Full-stack portfolio website showcasing my software projects.

## Tech Stack

### Backend
- **Java 21** (running on Java 25)
- **Spring Boot 3.5.6**
- **Gradle 8.14** - Build tool
- **H2 Database** (development)
- **JPA/Hibernate** - ORM

### Frontend
- TypeScript
- Vite
- Vanilla JavaScript
- CSS3


## Project Structure
```
portfolio-website/
├── backend/          # Spring Boot REST API (Gradle)
└── frontend/         # TypeScript UI
```

## Running Locally

### Prerequisites
- Java 17+
- Node.js 18+
- npm

### Backend (Gradle)
```bash
cd backend
```
Runs on: http://localhost:8080

**Gradle Commands:**
```bash
# Build project
.\gradlew.bat clean build

# Run tests only
.\gradlew.bat test

# Run without tests
.\gradlew.bat build -x test

# Clean build artifacts
.\gradlew.bat clean

# List all tasks
.\gradlew.bat tasks
```

##  Build Performance

**Clean build:** ~19 seconds  
**Incremental build:** ~2 seconds  
**Gradle's incremental compilation saves significant development time!**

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
- GitHub: [@mariasalazar1013](https://github.com/mariasalazar1013)

## 📝 License

MIT License