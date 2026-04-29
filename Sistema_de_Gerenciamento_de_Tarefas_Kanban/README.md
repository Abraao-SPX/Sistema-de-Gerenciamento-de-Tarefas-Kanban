# Sistema de Gerenciamento de Tarefas Kanban

Um sistema abrangente de gerenciamento de tarefas no estilo Kanban, desenvolvido em Java utilizando o framework Spring Boot.

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot** (Web, Data JPA, Validation)
- **H2 Database** (para uso em desenvolvimento/testes)
- **PostgreSQL** (para uso em produção)
- **Swagger UI** (Springdoc OpenAPI para documentação da API)
- **Maven** (Gerenciamento de dependências)

## 📋 Pré-requisitos

Certifique-se de ter instalado em sua máquina:
- [Java Development Kit (JDK) 21+](https://jdk.java.net/21/)
- [Maven](https://maven.apache.org/download.cgi) (opicional, pois o projeto utiliza Maven Wrapper)

## 🔧 Configuração e Instalação

1. Clone o repositório:
```bash
git clone https://github.com/Abraao/Sistema_de_Gerenciamento_de_Tarefas_Kanban.git
```

2. Navegue até a pasta do projeto:
```bash
cd "Sistema de Gerenciamento de Tarefas Kanban/Sistema_de_Gerenciamento_de_Tarefas_Kanban"
```

3. Instale as dependências e faça a build do projeto:
```bash
./mvnw clean install
```

4. Inicie o servidor:
```bash
./mvnw spring-boot:run
```

## 📖 Documentação da API

Este projeto utiliza **Swagger UI** para apresentar de forma interativa a documentação da API. Com a aplicação rodando localmente, basta acessar no seu navegador:

[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html) (ou através da porta configurada no seu arquivo `application.properties`).

## 🧪 Testes

Para rodar os testes da aplicação:
```bash
./mvnw test
```

## ✒️ Autoria

Desenvolvido por **Abraão**.

