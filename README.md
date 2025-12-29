# AI Resume Analyzer

This project is an AI-powered Resume Analyzer built with Java 17, Spring Boot, PostgreSQL, and OpenAI API. It allows users to upload a resume (PDF), paste a job description, and receive a score and improvement suggestions using AI.

## Features
- Upload resume (PDF)
- Paste job description
- Score resume vs job description using AI
- Get improvement suggestions
- REST API
- PostgreSQL integration
- Docker support

## Tech Stack
- Java 17
- Spring Boot
- PostgreSQL
- OpenAI API (or similar LLM)
- Docker

## Getting Started

1. **Build the project:**
   ```
   mvn clean install
   ```
2. **Run the application:**
   ```
   mvn spring-boot:run
   ```
3. **API Endpoints:**
   - `/api/upload` - Upload resume (PDF)
   - `/api/score` - Submit job description and get score/suggestions

4. **Docker:**
   - Build and run with Docker (Dockerfile included)

## Configuration
- Configure PostgreSQL and OpenAI API keys in `src/main/resources/application.properties`.

---

*This project demonstrates prompt engineering, text comparison, and AI integration.*
