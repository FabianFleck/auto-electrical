# Plano técnico e de produto — funcionalidade: "atualização de status de serviço"

## 1) Objetivo
Permitir alterar o status de um serviço (ServiceCar) de forma segura, rastreável e com validação de regras de negócio e permissões.

## 2) Situação atual (sincronizada com o código)
- ServiceCarRequest NÃO contém o campo `status` (o payload de criação não fornece status).
- Ao criar um novo ServiceCar, o backend deve inicializar `status = OPEN`.
- Enum presente no código: `ServiceCarStatusEnum { OPEN, FINISHED, CANCELED }`.
- Tabela do banco (`service_cars`) já possui a coluna `status ENUM('OPEN','FINISHED','CANCELED')` conforme schema.sql.

## 3) Requisitos funcionais essenciais
- Endpoint para atualizar o status de um serviço existente.
- Validação da matriz de transições permitidas (definir com produto).
- Registro (audit) opcional de quem mudou o status e comentário.

## 4) API (proposta mínima)
- Método: PATCH
- URL: `/api/v1/service-cars/{id}/status`
- Corpo (JSON): `{ "newStatus": "FINISHED", "comment": "Serviço concluído" }`
- Respostas:
  - `200 OK` -> ServiceCar atualizado
  - `400 Bad Request` -> status inválido / transição proibida
  - `404 Not Found` -> serviço não encontrado

## 5) Regras de exemplo (sugestão a confirmar com produto)
- Transições permitidas mínimas (exemplo):
  - OPEN -> FINISHED
  - OPEN -> CANCELED
- Outras transições devem ser bloqueadas até definição explícita.

## 6) Observações de implementação (resumo, sem detalhar código)
- Não aceitar `status` no payload de criação: o serviço criado deve iniciar em `OPEN`.
- Implementar DTO `StatusUpdateRequest` (`newStatus`, `comment`) e endpoint PATCH.
- Validar permissões e regras de transição antes de persistir.
- Garantir transação atômica e testes para a matriz de transições.

## 7) Migração / BD
- O schema atual já contém a coluna `status` com os valores esperados; confirmar migrações em ambientes existentes se necessário.

## 8) Critérios de aceite
- Novo serviço criado sem `status` no request deve persistir com `status = OPEN`.
- Endpoint de update deve aplicar somente transições permitidas e devolver códigos corretos.

---
