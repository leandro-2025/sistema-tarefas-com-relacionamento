# Sistema de Tarefas API

API REST desenvolvida com Spring Boot para gerenciamento de usuários e tarefas.

## Autor:

- Leandro

## Funcionalidades

### Usuários
- Criar usuário
- Listar usuários
- Buscar usuário por ID
- Atualizar usuário
- Excluir usuário

### Tarefas
- Criar tarefa
- Listar tarefas
- Buscar tarefa por ID
- Atualizar tarefa
- Excluir tarefa

## Regras de Negócio

- Não é possível criar uma tarefa para um usuário inexistente.
- Não é possível excluir um usuário que possua tarefas cadastradas.
- Todas as operações validam a existência do ID informado.

## Tecnologias Utilizadas

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven

## Estrutura do Projeto

```text
controller/
service/
repository/
model/
dto/
exception/
Relacionamentos

Usuário → Tarefas

Um usuário pode possuir várias tarefas.
Uma tarefa pertence a apenas um usuário.
Endpoints
Usuários
Método	Endpoint
POST	/usuarios
GET	/usuarios
GET	/usuarios/{id}
PUT	/usuarios/{id}
DELETE	/usuarios/{id}
Tarefas
Método	Endpoint
POST	/tarefas
GET	/tarefas
GET	/tarefas/{id}
PUT	/tarefas/{id}
DELETE	/tarefas/{id}
