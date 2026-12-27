# Sileo.2

Sileo.2 is a personal digital space for readers and aspiring writers. It combines a digital library and a literary archive, allowing users to manage their reading activities and create their own literary works.

The project is developed as an interdisciplinary school project, combining software development, object-oriented programming, databases, and virtualization and cloud technologies.

## Technologies

- **Java 11** – application logic
- **Maven** – project and dependency management
- **PostgreSQL 18** – relational database
- **JDBC** – database connectivity
- **BCrypt** – password hashing
- **Docker** – application and database containerization
- **Docker Compose** – local multi-container environment
- **Kubernetes (Kind)** – container orchestration
- **GitHub Actions** – CI/CD automation
- **GitHub Container Registry (GHCR)** – Docker image storage

## Features

- **User accounts** – registration and login with password hashing.
- **Books and authors** – adding and retrieving books and authors, including their relationships.
- **Personal library** – managing reading lists, reading status, ratings, reviews, and reading dates.
- **Literary works** – creating, viewing, and editing personal works.
- **Publishing** – setting literary works as private or public.
- **Comments** – adding and viewing comments on public works.

## Database

The PostgreSQL database consists of seven tables:

| Table | Description |
|---|---|
| `users` | User accounts |
| `book` | Books |
| `author` | Authors |
| `book_author` | Relationships between books and authors |
| `reading_entry` | Personal reading records |
| `literary_work` | User-created literary works |
| `comment` | Comments on literary works |

The database schema is located in `src/main/resources/schema.sql`.

## Project Structure

```text
.
├── src/
│   └── main/
│       ├── java/bg/sileo/
│       │   ├── dao/
│       │   ├── model/
│       │   ├── service/
│       │   ├── DatabaseConnection.java
│       │   ├── HealthServer.java
│       │   └── Main.java
│       └── resources/
│           └── schema.sql
├── k8s/
│   ├── app.yaml
│   ├── configmap.yaml
│   ├── database.yaml
│   └── db-init-configmap.yaml
├── .github/
│   └── workflows/
│       └── ci-cd.yml
├── Dockerfile
├── .dockerignore
├── docker-compose.yml
└── pom.xml
```

## Running with Docker Compose

The easiest way to start the application and database locally is with Docker Compose.

1. Make sure Docker and Docker Compose are installed.
2. Set the database password as an environment variable:

```bash
export SILEO_DB_PASSWORD='your_password'
```

3. Build and start the containers:

```bash
docker compose up -d --build
```

4. Check the running containers:

```bash
docker compose ps
```

The application is available on port `8080`, and PostgreSQL is exposed on port `5433`.

### Health Endpoints

The application provides two HTTP endpoints:

- `GET /health` – checks whether the application is running.
- `GET /db-health` – checks the database connection.

They can be accessed locally:

```bash
curl http://localhost:8080/health
curl http://localhost:8080/db-health
```

To stop the containers:

```bash
docker compose down
```

The PostgreSQL data is stored in a named Docker volume and is preserved when the containers are stopped and removed.

## Kubernetes Deployment

The project includes Kubernetes manifests for deploying the application and database.

The configuration uses:

- **Deployment** for the Java application.
- **StatefulSet** for PostgreSQL.
- **Services** for communication between components.
- **ConfigMap** for non-sensitive configuration.
- **Secret** for database credentials.
- **PersistentVolumeClaim** for database storage.

The manifests are located in the `k8s/` directory.

A local deployment can be performed using a running Kind cluster:

1. Create the Kubernetes Secret:

```bash
kubectl create secret generic sileo2-secret \
  --from-literal=POSTGRES_PASSWORD='your_password' \
  --from-literal=SILEO_DB_PASSWORD='your_password'
```

2. Apply the configuration:

```bash
kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/db-init-configmap.yaml
```

3. Deploy the database:

```bash
kubectl apply -f k8s/database.yaml
```

4. Deploy the application after building and loading its Docker image into the Kind cluster:

```bash
kubectl apply -f k8s/app.yaml
```

5. Check the deployment:

```bash
kubectl get pods
kubectl get services
kubectl get pvc
```

## CI/CD Pipeline

Sileo.2 uses GitHub Actions to automate the build and deployment process.

The workflow is defined in `.github/workflows/ci-cd.yml` and is triggered by pushes and pull requests targeting the `main` branch.

The pipeline consists of three jobs:

1. **Build** – checks out the repository, sets up Java 11, and builds the project using Maven.
2. **Docker** – builds the Docker image and pushes it to GitHub Container Registry (GHCR), using the commit SHA as a unique image tag.
3. **Deploy** – creates a Kind Kubernetes cluster, loads the application image, configures the database credentials, and deploys the application and database.

The deployment job uses a temporary Kubernetes cluster created during the GitHub Actions run.

The database password is stored as a GitHub Actions repository secret and is not included in the repository.

## Current Status

The Java backend and database operations have been implemented.

The project has been containerized using Docker and Docker Compose and deployed locally to Kubernetes using Kind.

Database persistence, application health endpoints, and Kubernetes rolling updates have been tested.

The GitHub Actions CI/CD pipeline has also been executed successfully.

The project currently provides a Java backend with HTTP health endpoints. A graphical user interface and a full REST API are not included in the current implementation.