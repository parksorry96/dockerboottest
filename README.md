# Spring Boot Test Project

## 프로젝트 설정

### 환경변수 설정
프로젝트 실행 전에 환경변수를 설정해야 합니다.

1. `.env.example` 파일을 복사하여 `.env` 파일을 생성합니다:
```bash
cp .env.example .env
```

2. `.env` 파일을 열어 본인 환경에 맞게 수정합니다:
```
# Database Configuration
DB_HOST=localhost
DB_PORT=1521
DB_SERVICE=xe
DB_USERNAME=spring
DB_PASSWORD=spring

# Server Configuration
SERVER_PORT=8080

# Log Configuration
LOG_PATH=./logs
LOG_LEVEL=info

# Profile
SPRING_PROFILES_ACTIVE=dev
```

### 데이터베이스 설정
- Oracle Database가 필요합니다 (현재 Oracle 11g 드라이버 사용)
- 기본 설정: localhost:1521:xe
- 사용자: spring / 비밀번호: spring

### 실행 방법

1. Maven Wrapper를 사용한 실행:
```bash
./mvnw spring-boot:run
```

2. 환경변수와 함께 실행:
```bash
export $(cat .env | xargs) && ./mvnw spring-boot:run
```

3. 특정 프로파일로 실행:
```bash
./mvnw spring-boot:run -Dspring.profiles.active=dev
```

### 주요 기능
- Spring Boot 3.4.7
- Spring Security
- Spring Data JPA
- WebSocket
- Swagger UI (현재 비활성화)
- JWT 인증

### 접속 정보
- 기본 포트: 8080 (환경변수로 변경 가능)
- JSP View: /WEB-INF/views/