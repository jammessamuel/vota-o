# CoopVote - Projeto completo (Backend + Frontend)

Projeto exemplo para desafio técnico: **sistema de votação** inspirado no cooperativismo.

## Estrutura
- backend/: Spring Boot (Java 21)
- frontend/: React (Vite) + Tailwind
- docker-compose.yml: Postgres + RabbitMQ + backend

## Rodando com Docker
```bash
docker-compose up --build
```

Backend: http://localhost:8080  
Frontend dev: http://localhost:5173 (rodando dentro de frontend com `npm run dev`)

