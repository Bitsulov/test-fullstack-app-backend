# Test-fullstack-app-frontend
### Backend application.
- Technologies Stack:
    - Language: Java
    - Framework: Spring Boot
    - Build tool: Maven
    - Other:
        - JWT Authentication
        - Rest API
        - Flyway
        - Spring Security
        - PostgreSQL Database
> This repository is submodule of main repository ([Test-fullstack-app](https://github.com/Bitsulov/test-fullstack-app.git)) that runs using docker compose.
---
## Structure
- Backend/
    - .mvn/
    - src/ - source code
      - main/java/com/example/test/
        - configs/
        - controller/
        - dtos/
        - exceptions/
        - models/
        - repositories`/
        - security`/
        - services/
        - utils/
        - TestApplication.java - entry point
    - pom.xml - app dependencies
    - mvnw
---
## Dependencies and requirements
- **JDK 17+** - Java Development Kit
- **Docker** - platform for build and run apps in insulated containers
- **Docker Compose** (if run docker compose) - tool for simple run multiple containers in single virtual network
## Installation and run
> The run must be done in the *main repository ([Test-fullstack-app](https://github.com/Bitsulov/test-fullstack-app.git))*.

**Run backend container (development):**
```bash
  docker compose -p test-fullstack-dev -f docker-compose-dev.yml --env-file <YOUR_DEV_ENV_FILE> up backend -d
```
**Run backend container (production):**
```bash
  docker compose -p test-fullstack-prod -f docker-compose-prod.yml --env-file <YOUR_PROD_ENV_FILE> up backend -d
```
---
## Configuration
Required create .env file with variables:
1. `POSTGRES_URL=` - JDBC Postgres connection URL
2. `DB_NAME=`
3. `POSTGRES_USERNAME=`
4. `POSTGRES_PASSWORD=`
5. `JWT_ACCESS_TIME=` - JWT access token expires in (milliseconds)
6. `JWT_REFRESH_TIME=` - JWT refresh token expires in (milliseconds)
7. `JWT_SECRET=` - HMAC secret key used for JWT signing (HS256 / HS512)
---
## Links
1. **main repository ([Test-fullstack-app](https://github.com/Bitsulov/test-fullstack-app.git))**
2. **frontend repository ([Test-fullstack-app-frontend](https://github.com/Bitsulov/test-fullstack-app-frontend.git))**
