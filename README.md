# Sistema de Agendamento de Consultas

Projeto de exemplo desenvolvido em Java com Spring Boot para gerenciar um sistema simples de agendamento de consultas.

## Visão geral

Este projeto expõe uma API REST que permite:

- criar consultas
- listar todas as consultas
- buscar uma consulta por ID
- cancelar (remover) uma consulta por ID

O sistema utiliza uma arquitetura simples com camadas de controller, service e repository.

## Estrutura do projeto

- `agendamento/pom.xml` - arquivo de configuração do Maven
- `agendamento/src/main/java/com/fametro/agendamento/AgendamentoApplication.java` - aplicação Spring Boot
- `agendamento/src/main/java/com/fametro/agendamento/controller/ConsultaController.java` - controlador REST
- `agendamento/src/main/java/com/fametro/agendamento/service/ConsultaService.java` - lógica de negócio
- `agendamento/src/main/java/com/fametro/agendamento/repository/ConsultaRepository.java` - repositório em memória
- `agendamento/src/main/java/com/fametro/agendamento/model/Consulta.java` - entidade de domínio

## Tecnologias utilizadas

- Java 25
- Spring Boot 4.0.6
- Spring Web
- Maven (com `mvnw` / `mvnw.cmd`)
- API REST

## Como executar

No diretório do projeto `agendamento`, execute o comando:

```powershell
.\\mvnw spring-boot:run
```

Ou, se preferir usar Maven instalado globalmente:

```powershell
mvn spring-boot:run
```

A aplicação será iniciada na porta `8080` por padrão.

## Endpoints disponíveis

Base URL: `http://localhost:8080/consultas`

- `POST /consultas`
  - Cria uma nova consulta.
  - Corpo JSON de exemplo:
    ```json
    {
      "id": 1,
      "paciente": "João Silva",
      "data": "2026-06-01 10:00",
      "especialidade": "Cardiologia"
    }
    ```

- `GET /consultas`
  - Lista todas as consultas cadastradas.

- `GET /consultas/{id}`
  - Busca uma consulta pelo seu ID.

- `DELETE /consultas/{id}`
  - Cancela (remove) a consulta com o ID informado.

## Funcionamento interno

- `ConsultaController` define os endpoints REST e delega as requisições para a camada de serviço.
- `ConsultaService` contém as regras básicas de negócio e chama o repositório.
- `ConsultaRepository` armazena os dados em uma lista em memória (`ArrayList`).
- `Consulta` é a classe de domínio com os atributos `id`, `paciente`, `data` e `especialidade`.

## Observações

- O armazenamento é temporário e em memória, ou seja, os dados são perdidos quando a aplicação é reiniciada.
- Não há validação de dados, tratamento de exceções customizado ou persistência em banco de dados.

## Possíveis melhorias

- Persistência em banco de dados com Spring Data JPA
- Validação de entrada usando `@Valid` e `@NotNull`
- Tratamento de erros e respostas padronizadas
- Atualização de consultas via `PUT` ou `PATCH`
- Autenticação e autorização
- Camadas de DTO para separar entidade de domínio da API
