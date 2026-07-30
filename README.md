# 🛡️ SentinelHR - Secure Employee Management System

SentinelHR is a secure Employee Management System developed using **Spring Boot** with a focus on implementing real-world cybersecurity best practices. The application demonstrates secure authentication, role-based access control, containerization, HTTPS deployment, and security testing using industry-standard tools.

---

## 📌 Features

- 🔐 Secure Login using Spring Security
- 👥 Role-Based Access Control (Admin & Employee)
- 🔑 BCrypt Password Encryption
- 👨‍💼 Employee Management (CRUD Operations)
- 📊 Dashboard with Employee Statistics
- 🗄️ H2 In-Memory Database
- 🐳 Dockerized Deployment
- 🌐 HTTPS using NGINX Reverse Proxy
- ☁️ AWS EC2 Deployment
- 🛡️ SSH Hardening
- 🔍 Security Testing using Semgrep, OWASP ZAP, and Trivy
- 📋 STRIDE Threat Modeling

---

# 🏗️ System Architecture

```
                Browser
                    │
                 HTTPS
                    │
        NGINX Reverse Proxy
                    │
          Spring Boot Application
                    │
            Spring Security
                    │
              Spring Data JPA
                    │
               H2 Database
```

---

# 🛠️ Technology Stack

| Category | Technology |
|----------|------------|
| Backend | Spring Boot 3 |
| Security | Spring Security |
| Database | H2 Database |
| ORM | Spring Data JPA |
| Template Engine | Thymeleaf |
| Build Tool | Maven |
| Containerization | Docker |
| Reverse Proxy | NGINX |
| Cloud | AWS EC2 |
| Language | Java 21 |

---

# 🔒 Security Features

## Authentication

- Spring Security
- BCrypt Password Hashing
- Session-Based Authentication
- Custom UserDetailsService

## Authorization

### ADMIN

- Add Employees
- Edit Employees
- Delete Employees
- View Dashboard

### EMPLOYEE

- Login
- View Employee Dashboard

---

# 🌐 Network Security

## HTTPS

Configured using **NGINX Reverse Proxy**

Security Headers:

- HSTS
- Content Security Policy (CSP)
- X-Frame-Options
- X-Content-Type-Options
- Referrer Policy

---

# 🔐 SSH Hardening

Implemented the following security measures on the AWS EC2 server:

- Disabled Root Login
- Disabled Password Authentication
- Enabled SSH Key Authentication
- Restricted Login Users
- Limited Login Attempts
- Configured Idle Session Timeout

---

# 🐳 Docker Deployment

The application uses a multi-stage Docker build.

### Build Image

```bash
docker build -t sentinelhr .
```

### Run Container

```bash
docker run -d --name sentinelhr-app -p 8080:8080 sentinelhr
```

### View Running Containers

```bash
docker ps
```

### View Logs

```bash
docker logs sentinelhr-app
```

---

# 🚀 Running the Application

## Clone the Repository

```bash
git clone https://github.com/yourusername/SentinelHR.git
cd SentinelHR
```

## Build

```bash
mvn clean install
```

## Run

```bash
mvn spring-boot:run
```

Open:

```
http://localhost:8080/login
```

---

# 👤 Default Users

| Username | Password | Role |
|----------|----------|------|
| admin | admin123 | ADMIN |
| employee | employee123 | EMPLOYEE |

---

# 🔍 Security Testing

## Semgrep (SAST)

```bash
semgrep --config=auto .
```

Static code analysis for identifying security vulnerabilities.

---

## OWASP ZAP (DAST)

Performed dynamic security testing against the running application.

Checked for:

- Authentication Issues
- Missing Security Headers
- XSS
- SQL Injection
- Session Management

---

## Trivy

```bash
trivy image sentinelhr
```

Scanned the Docker image for:

- Known CVEs
- Vulnerable Packages
- Container Security Issues

---

# 🛡️ Threat Modeling

Threat analysis was performed using the STRIDE framework.

- Spoofing
- Tampering
- Repudiation
- Information Disclosure
- Denial of Service
- Elevation of Privilege

Each threat was analyzed with corresponding mitigation strategies.

---

# 📸 Screenshots

Add screenshots here:

- Login Page
- Dashboard
- Employee Management
- Docker Container
- AWS EC2 Deployment
- HTTPS Browser Lock
- OWASP ZAP Report
- Semgrep Scan
- Trivy Scan

---

# 📚 Future Enhancements

- JWT Authentication
- Multi-Factor Authentication (MFA)
- OAuth2 Login
- PostgreSQL Integration
- CI/CD Pipeline
- Kubernetes Deployment
- Centralized Logging & Monitoring

---

# 👨‍💻 Author

**Nilesh Dokuparthi**

- Master's Student – Applied Computer Science
- Spring Boot | Java | AWS | Docker | Cybersecurity

---

# 📄 License

This project is developed for educational purposes as part of an IT Security course.
