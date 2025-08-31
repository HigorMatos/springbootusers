# Users API (Spring Boot 3 + Java 17) — Deploy no Railway

API REST simples de usuários para o desafio da DIO. Inclui:
- Spring Boot 3, Java 17
- JPA + H2 (dev) e PostgreSQL (prod)
- Validação, tratamento de erros
- OpenAPI/Swagger em `/swagger-ui.html`
- Dockerfile pronto para deploy na **Railway**

## Endpoints
- `GET /users`
- `GET /users/{id}`
- `POST /users` — body: `{"name":"Fulano","email":"fulano@exemplo.com"}`
- `PUT /users/{id}` — body igual ao POST
- `DELETE /users/{id}`

## Rodando localmente
```bash
# Java 17 + Maven instalados
mvn spring-boot:run
# Abrir Swagger: http://localhost:8080/swagger-ui.html
```

## Perfil de produção (Railway)
O arquivo `application.yml` possui um perfil `prod` que lê variáveis de ambiente. No Railway, crie um projeto **"Deploy from Repo"** e configure as variáveis:

```
SPRING_PROFILES_ACTIVE=prod
SPRING_DATASOURCE_URL=jdbc:postgresql://<host>:<port>/<database>
SPRING_DATASOURCE_USERNAME=<usuario>
SPRING_DATASOURCE_PASSWORD=<senha>
```

Se você usar o add-on de PostgreSQL do Railway, copie os valores fornecidos e mapeie para as envs acima.

## Deploy com Docker (recomendado no Railway)
O projeto possui **Dockerfile** multi-stage. No Railway:
1. Crie novo projeto -> **Deploy from GitHub Repo**
2. Em *Settings* defina o *Service Type* como **Dockerfile**
3. Em *Variables*, adicione as variáveis listadas acima.
4. Salve. O Railway vai buildar a imagem e iniciar o container na porta `${PORT}` automaticamente (o app usa `server.port=${PORT:8080}`).

## Healthcheck
Ative o endpoint do Actuator (já incluso). Exemplos:
- `/actuator/health`
- `/actuator/info`

## Licença
MIT — 2025-08-31
