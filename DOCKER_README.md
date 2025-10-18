# Docker Setup for ADS Web API

This document provides instructions for running the ADS Web API application using Docker.

## Prerequisites

- Docker Desktop installed and running
- Docker Compose (included with Docker Desktop)

## Quick Start

### Option 1: Using Docker Compose (Recommended)

1. **Build and start all services:**
   ```bash
   docker-compose up --build
   ```

2. **Run in detached mode:**
   ```bash
   docker-compose up -d --build
   ```

3. **Stop the services:**
   ```bash
   docker-compose down
   ```

4. **Stop and remove volumes:**
   ```bash
   docker-compose down -v
   ```

### Option 2: Using Docker directly

1. **Build the application image:**
   ```bash
   docker build -t adswebapi .
   ```

2. **Run the application (with external MySQL):**
   ```bash
   docker run -p 8080:8080 \
     -e SPRING_DATASOURCE_URL=jdbc:mysql://host.docker.internal:3306/adsdb \
     -e SPRING_DATASOURCE_USERNAME=adsuser \
     -e SPRING_DATASOURCE_PASSWORD=adspassword \
     adswebapi
   ```

## Services

### Application
- **Port:** 8080
- **Health Check:** http://localhost:8080/actuator/health (if actuator is enabled)
- **API Base URL:** http://localhost:8080

### MySQL Database
- **Port:** 3306
- **Database:** adsdb
- **Username:** adsuser
- **Password:** adspassword
- **Root Password:** rootpassword

## Environment Variables

The following environment variables can be configured:

- `SPRING_DATASOURCE_URL`: Database connection URL
- `SPRING_DATASOURCE_USERNAME`: Database username
- `SPRING_DATASOURCE_PASSWORD`: Database password
- `SPRING_JPA_HIBERNATE_DDL_AUTO`: Hibernate DDL mode (default: update)
- `SPRING_JPA_PROPERTIES_HIBERNATE_DIALECT`: Hibernate dialect

## Development

### Rebuilding after code changes:
```bash
docker-compose up --build
```

### Viewing logs:
```bash
docker-compose logs -f app
```

### Accessing the database:
```bash
docker-compose exec mysql mysql -u adsuser -p adsdb
```

## Troubleshooting

### Port conflicts
If port 8080 or 3306 are already in use, modify the ports in `docker-compose.yml`:
```yaml
ports:
  - "8081:8080"  # Change 8080 to 8081
```

### Database connection issues
1. Ensure MySQL container is healthy before starting the app
2. Check database credentials in docker-compose.yml
3. Verify network connectivity between containers

### Memory issues
If you encounter memory issues, adjust JVM settings in the Dockerfile:
```dockerfile
ENV JAVA_OPTS="-Xmx1g -Xms512m"
```

## API Endpoints

Once the application is running, you can access:

- **Patients API:** http://localhost:8080/adsweb/api/v1/patient
- **Addresses API:** http://localhost:8080/adsweb/api/v1/address
- **H2 Console (if using H2):** http://localhost:8080/h2-console

## Cleanup

To remove all containers, networks, and volumes:
```bash
docker-compose down -v
docker system prune -a
```
