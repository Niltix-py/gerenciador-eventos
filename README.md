# Gerenciador de Eventos

Aplicação full stack para criar eventos e controlar seus participantes. Trabalho Final de Frameworks Web II (Unilavras).

Cada usuário cria uma conta, vê os eventos cadastrados e gerencia os seus: edita, exclui e inscreve participantes até o limite de vagas.

## Integrantes

- Nilton Neves Da Silva Júnior

## Links

- Vídeo de demonstração: (https://unilavrasedu-my.sharepoint.com/:v:/g/personal/nilton_nevesjr_sou_unilavras_edu_br/IQC1xGCXTPOEQr1JNcW_N_f_ActtBZs-roMzTtnu-uGL2fM?nav=eyJyZWZlcnJhbEluZm8iOnsicmVmZXJyYWxBcHAiOiJPbmVEcml2ZUZvckJ1c2luZXNzIiwicmVmZXJyYWxBcHBQbGF0Zm9ybSI6IldlYiIsInJlZmVycmFsTW9kZSI6InZpZXciLCJyZWZlcnJhbFZpZXciOiJNeUZpbGVzTGlua0NvcHkifX0&e=TXAs1t)

## Tecnologias

- **Backend:** Java 25, Spring Boot 4.1, Spring Data JPA, Spring Security, JWT, H2, Swagger (springdoc-openapi)
- **Frontend:** React 19, Vite, React Router, Axios, Material-UI

## Como executar

Pré-requisitos: Java 25 ou superior e Node.js 24 ou superior. O Maven é baixado pelo wrapper incluído no projeto.

### 1. Backend

```bash
cd backend
./mvnw spring-boot:run
```

No PowerShell, use `.\mvnw.cmd spring-boot:run`. Quem tem o Maven instalado pode usar `mvn spring-boot:run`.

- API: http://localhost:8080
- Swagger UI: http://localhost:8080/swagger-ui/index.html

### 2. Frontend

Em outro terminal:

```bash
cd frontend
npm install
npm run dev
```

Acesse http://localhost:5173 e crie uma conta.

### Testes do backend

```bash
cd backend
./mvnw test
```

## Variáveis de ambiente

Todas são opcionais para rodar localmente.

| Variável | Onde | Padrão | Uso |
|---|---|---|---|
| `JWT_SECRET` | backend | chave aleatória a cada início | Assina os tokens (mínimo de 32 caracteres). Sem ela, é preciso entrar de novo após reiniciar o backend. |
| `DB_URL` | backend | `jdbc:h2:file:./data/eventos` | Endereço do banco H2 |
| `SERVER_PORT` | backend | `8080` | Porta da API |
| `CORS_ORIGIN` | backend | `http://localhost:5173` | Endereço do frontend liberado |
| `VITE_API_URL` | frontend | `http://localhost:8080` | Endereço da API (veja `.env.example`) |

## Endpoints

| Método | Rota | Acesso |
|---|---|---|
| POST | `/auth/register` | público |
| POST | `/auth/login` | público |
| GET | `/eventos` | com token |
| GET | `/eventos/{id}` | com token |
| POST | `/eventos` | com token |
| PUT | `/eventos/{id}` | organizador |
| DELETE | `/eventos/{id}` | organizador |
| GET | `/eventos/{eventoId}/participantes` | organizador |
| POST | `/eventos/{eventoId}/participantes` | organizador |
| DELETE | `/eventos/{eventoId}/participantes/{id}` | organizador |

Para testar no Swagger, faça login em `/auth/login`, copie o `token` e informe-o no botão **Authorize**.

## Modelagem

- **Usuario** 1:N **Evento** (um usuário organiza vários eventos)
- **Evento** 1:N **Participante** (excluir o evento exclui os participantes)

## Estrutura

```
backend/src/main/java/com/example/eventos
├── auth         geração e validação do JWT
├── config       segurança, CORS e Swagger
├── controller   endpoints REST
├── dto          dados de entrada e saída
├── exception    tratamento de erros
├── model        entidades JPA
├── repository   acesso ao banco
└── service      regras de negócio

frontend/src
├── components   componentes reutilizáveis
├── contexts     estado do login
├── pages        telas
├── services     chamadas à API (axios)
└── utils        funções auxiliares
```
