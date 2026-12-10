# ByteBank API

API REST para gerenciamento bancário, desenvolvida com Java e Spring Boot.

## Sobre o projeto

O ByteBank é uma aplicação bancária que permite cadastrar contas, consultar saldos, realizar depósitos, saques e transferências entre contas, além de consultar o histórico de transações.

O projeto foi desenvolvido com foco em organização de código, arquitetura em camadas, persistência de dados e desenvolvimento de APIs REST.

## Tecnologias utilizadas

- Java 27
- Spring Boot 4.2.0
- Maven
- Spring Web MVC
- Spring Data JPA
- Hibernate
- Banco de dados H2
- JUnit 5
- Mockito
- IntelliJ IDEA

## Funcionalidades

- Cadastro de contas bancárias.
- Consulta de contas.
- Atualização e exclusão de contas.
- Depósitos e saques.
- Transferências entre contas.
- Cálculo de tarifas.
- Histórico de transações.
- Persistência com JPA.
- Tratamento global de exceções.
- Testes automatizados.

## Endpoints

Base URL: `http://localhost:8080`

| Método | Endpoint | Descrição |
|---|---|---|
| POST | `/api/contas` | Criar conta |
| GET | `/api/contas` | Listar contas |
| GET | `/api/contas/{id}` | Consultar conta |
| PUT | `/api/contas/{id}` | Atualizar conta |
| DELETE | `/api/contas/{id}` | Excluir conta |
| POST | `/api/contas/{id}/depositar?valor=100` | Depositar |
| POST | `/api/contas/{id}/sacar?valor=50` | Sacar |
| GET | `/api/contas/tarifa?valor=100&tipo=PADRAO` | Calcular tarifa |
| POST | `/api/contas/transferir` | Transferir valores |
| GET | `/api/contas/{id}/transacoes` | Consultar histórico |

### Exemplo de cadastro

Requisição:

`POST /api/contas`

```json
{
  "titular": "aleatorio",
  "saldoInicial": 500.00
}
```

### Exemplo de transferência

`POST /api/contas/transferir?origemId=1&destinoId=2&valor=100&tipoTarifa=PADRAO`

## Como executar

1. Clone o repositório.
2. Abra o projeto na IntelliJ IDEA.
3. Aguarde o Maven baixar as dependências.
4. Execute a classe principal da aplicação.
5. Acesse `http://localhost:8080/api/contas`.

## Banco de dados

O projeto utiliza H2 em memória.

Os dados são armazenados durante a execução da aplicação e reiniciados quando ela é encerrada.

## Testes

Os testes automatizados podem ser executados pelo IntelliJ IDEA ou pelo Maven:

```bash
mvn test
```

## Arquitetura

O projeto utiliza uma organização em camadas:

- **Controller:** recebe e responde às requisições HTTP.
- **Service:** concentra as regras de negócio.
- **Repository:** realiza operações de persistência.
- **Model:** representa as entidades do sistema.
- **DTO:** controla os dados recebidos e enviados pela API.
- **Strategy:** organiza diferentes estratégias de cálculo e operações.

## Autor

Desenvolvido como projeto de estudo e prática de desenvolvimento Backend com Java.
