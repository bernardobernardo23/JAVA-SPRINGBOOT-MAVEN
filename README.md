API REST: Gerenciador de Tarefas (To-Do List)
================================================

Este projeto implementa uma API RESTful completa para o gerenciamento de tarefas, conforme solicitado no trabalho prático, utilizando o ecossistema Spring Boot. A API segue o padrão CRUD (Create, Read, Update, Delete) com persistência de dados em um banco **PostgreSQL**.

ALUNOS : BERNARDO DE LIMA DA SILVA, PEDRO HOLTMAN, VICENTE CAPRI

[VIDEO DO SISTEMA FUNCIONANDO](https://youtu.be/lGoTrU--vXs)

Tecnologias Utilizadas
-------------------------

O projeto atende a todos os requisitos técnicos obrigatórios do trabalho:

*   **Linguagem:** Java 21 (Compatível com Java 17+)
    
*   **Framework:** Spring Boot 3.x
    
*   **Gerenciador de Dependências:** Maven
    
*   **Banco de Dados:** PostgreSQL (Conexão via JDBC)
    
*   **Persistência:** Spring Data JPA (com Hibernate)
    
*   **Servidor:** Tomcat Embarcado (Rodando na porta 8081)
    
-------------------------


Como Executar o Projeto (Setup)
-----------------------------------

Siga os passos abaixo para subir a aplicação localmente:

### 1\. Pré-requisitos

Certifique-se de que as seguintes ferramentas estão instaladas e configuradas:

*   Java Development Kit (**JDK 17 ou superior**).
    
*   **Apache Maven** (configurado no PATH).
    
*   Servidor **PostgreSQL** (rodando na porta 5432).
    

### 2\. Configuração do Banco de Dados

1.  Crie um banco de dados vazio no PostgreSQL (via pgAdmin ou terminal) chamado **tarefas\_db**.
    
2.  Propertiesspring.datasource.url=jdbc:postgresql://localhost:5432/tarefas\_dbspring.datasource.username=seu\_usuario\_postgresspring.datasource.password=sua\_senha\_postgres
    

### 3\. Inicialização da API

1.  Abra o terminal na pasta raiz do projeto.
    
2.  Bashmvn spring-boot:run
    

A aplicação será iniciada na porta **8081** com o caminho de contexto **/tarefas-api**. O Hibernate criará automaticamente a tabela tarefa na primeira execução (ddl-auto=update).

 Atendimento aos Critérios de Avaliação
-----------------------------------------

### 1\. Mapeamento da Entidade (Tarefa.java)

A entidade Tarefa foi modelada com sucesso, utilizando as anotações do Jakarta Persistence:

*   **id:** long, Chave Primária, gerada via GenerationType.IDENTITY.
    
*   **descricao:** String, nullable = false e length = 100.
    
*   **concluida:** boolean, valor padrão false.
    
*   **prioridade:** int, nullable = false.
    

### Validações de Dados

O projeto implementa as validações de dados conforme solicitado no desafio:

*   **descricao**: Utiliza @NotBlank e @Size(max = 100).
    
*   **prioridade**: Utiliza @Min(1) e @Max(5).
    

Ao tentar criar uma tarefa com dados inválidos (ex: prioridade 0 ou descrição vazia), a API retornará o status **400 Bad Request**.

### 3\. Repositório e Consultas Customizadas

A interface TarefaRepository implementa as seguintes consultas derivadas do Spring Data JPA:

*   findByDescricaoContainingIgnoreCase(String descricao): Para o filtro opcional de listagem.
    
*   findByConcluida(boolean concluida): Para o endpoint /pendentes.
