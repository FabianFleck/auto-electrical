 # Auto Electrical - Documentação do Sistema

## Visão Geral
Este é um sistema de gerenciamento para uma auto elétrica, desenvolvido com Spring Boot 3.1.4 e Java 17. O projeto utiliza uma arquitetura REST e segue padrões de desenvolvimento modernos.

## Estrutura do Projeto

### Tecnologias Principais
- Java 17
- Spring Boot 3.1.4
- Maven
- H2 Database
- Spring Web
- Swagger (Documentação da API)

### Organização de Pacotes

```
br.com.auto.electrical/
├── config/
│   └── SwaggerConfig.java
├── error/
│   └── (Tratamento de erros)
├── mapper/
│   ├── CarMapper.java
│   ├── CustomerMapper.java
│   └── ServiceCarMapper.java
├── model/
│   ├── entity/
│   │   ├── CarEntity.java
│   │   ├── CustomerEntity.java
│   │   ├── ProductCarEntity.java
│   │   └── ServiceCarEntity.java
│   ├── enumeration/
│   │   ├── CarColorEnum.java
│   │   └── ServiceCarStatusEnum.java
│   ├── request/
│   │   ├── CarRequest.java
│   │   ├── CustomerRequest.java
│   │   ├── CustomerUpdateRequest.java
│   │   ├── ServiceCarRequest.java
│   │   └── ServiceCarProductRequest.java
│   └── response/
│       ├── CarResponse.java
│       ├── CarSimpleResponse.java
│       ├── CustomerResponse.java
│       ├── CustomerSimpleResponse.java
│       ├── ServiceCarResponse.java
│       └── ServiceCarProductResponse.java
├── repository/
│   ├── CarRepository.java
│   ├── CustomerRepository.java
│   └── ServiceCarRepository.java
├── resource/
│   ├── CarResource.java
│   ├── CustomerResource.java
│   └── ServiceCarResource.java
└── service/
    ├── CarService.java
    ├── CustomerService.java
    └── ServiceCarService.java

```

## Entidades Principais

### ServiceCar (Serviço Automotivo)
- Representa um serviço realizado em um veículo
- Atributos principais:
  - ID
  - Descrição
  - Data
  - Garantia
  - Valor Total
  - Status do Serviço ()
  - Cliente
  - Carro
  - Produtos utilizados

### Customer (Cliente)
- Gerencia informações dos clientes
- Possui relacionamento com serviços e carros

### Car (Carro)
- Armazena informações dos veículos
- Relaciona-se com clientes e serviços

### ProductCar (Produtos do Serviço)
- Registra produtos utilizados em cada serviço
- Relacionamento com ServiceCar

## Arquitetura

O sistema segue uma arquitetura em camadas:
1. **Resources**: Controllers REST para exposição da API
   2. Siga a conveção para a criação de uma Resource

    ```java
    @RequestMapping("/api/nomedorecurso")
    @RestController
    @Tag(name = "nomedorecurso", description = "Descrição do recurso")
    public class NomeDoRecursoResource {

        private final NomeDoRecursoService nomeDoRecursoService;

        public NomeDoRecursoResource(NomeDoRecursoService nomeDoRecursoService) {
            this.nomeDoRecursoService = nomeDoRecursoService;
        }

        @GetMapping("/{id}")
        public ResponseEntity<NomeDoRecursoResponse> getNomeDoRecursoById(@PathVariable Long id) {
            NomeDoRecursoResponse nomeDoRecursoResponse = nomeDoRecursoService.getNomeDoRecursoById(id);
            return ResponseEntity.ok(nomeDoRecursoResponse);
        }

        @PostMapping
        public ResponseEntity<NomeDoRecursoResponse> createNomeDoRecurso(@RequestBody NomeDoRecursoRequest request) {
            NomeDoRecursoResponse createdNomeDoRecurso = nomeDoRecursoService.createNomeDoRecurso(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(createdNomeDoRecurso);
        }

        // Outros endpoints (PUT, DELETE, etc.) podem ser adicionados aqui seguindo o mesmo padrão.
    }
    ```

2. **Services**: Camada de negócios
3. **Repositories**: Camada de acesso a dados
4. **Mappers**: Conversão entre DTOs e entidades
5. **Models**: DTOs e entidades do domínio

## APIs Disponíveis

O sistema oferece endpoints para:
- Gestão de Clientes (CRUD)
- Gestão de Carros (CRUD)
- Gestão de Serviços (CRUD)
- Consultas e relatórios

A documentação detalhada da API está disponível via Swagger.

## Padrões de Projeto Utilizados
- DTO Pattern (Request/Response objects)
  - Requests para entrada de dados
    - Utilizar padrão nominal com sufixo "Request"
  - Responses para saída de dados
    - Utilizar padrão nominal com sufixo "Response" ou "SimpleResponse" (para respostas simplificadas)
  - Validar dados de saída com javax.validation (ex: @NotNull, @Size, @Positive, etc)
  - Utilizar records com documentação io.swagger detalhando cada campo (description, example, etc)
- Repository Pattern
- Mapper Pattern
- REST Controllers
- Enums para valores constantes

## Configuração e Execução

O projeto utiliza Maven como gerenciador de dependências e pode ser executado com o comando:
```bash
mvn spring-boot:run
```

O banco de dados H2 é utilizado para desenvolvimento e testes.

