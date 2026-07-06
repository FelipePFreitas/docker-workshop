# API Test Runner

Aplicacao Java separada, empacotavel em `.jar`, criada para consumir a API em `http://localhost:8080` e validar os fluxos basicos de cliente e produto.

## Objetivo

- Testar a aplicacao atual sem alterar o servico principal.
- Executar chamadas HTTP contra a porta `8080`.
- Verificar o comportamento atual da API e apontar gaps entre o que existe hoje e o CRUD esperado.


## Comportamento do runner

- Executa testes HTTP sequenciais para cliente e produto.
- Gera saida em console com `PASS` e `FAIL`.
- Retorna `exit code 1` quando houver divergencias e `--fail-on-mismatch=true`.
- Retorna `exit code 0` quando todas as validacoes passam ou quando `--fail-on-mismatch=false`.

## Rotas Alvo

### Cliente

#### 1. Criar cliente

- Metodo: `POST`
- Rota: `/api/v1/client`
- Request esperado:

```json
{
  "name": "Cliente Runner",
  "email": "cliente.runner@foursys.com",
  "phone": "11999999999",
  "cep": "01001000"
}
```

- Response esperada:

```json
{
  "uuid": "3d9f3013-6d80-4ec9-a9e6-2b50cb766f09",
  "name": "Cliente Runner",
  "email": "cliente.runner@foursys.com",
  "cep": "01001000",
  "address": {
    "street": "Praca da Se",
    "cep": "01001-000",
    "state": "SP",
    "city": "Sao Paulo",
    "neighborhood": "Se",
    "service": "open-cep"
  },
  "createDate": "2026-07-06T17:15:00-03:00"
}
```

#### 2. Listar clientes

- Metodo: `GET`
- Rota: `/api/v1/client`
- Request esperado: sem body
- Response esperada:

```json
[
  {
    "uuid": "3d9f3013-6d80-4ec9-a9e6-2b50cb766f09",
    "name": "Cliente Runner",
    "email": "cliente.runner@foursys.com",
    "cep": "01001000",
    "address": {
      "street": "Praca da Se",
      "cep": "01001-000",
      "state": "SP",
      "city": "Sao Paulo",
      "neighborhood": "Se",
      "service": "open-cep"
    },
    "createDate": "2026-07-06T17:15:00-03:00"
  }
]
```

#### 3. Buscar cliente por id

- Metodo: `GET`
- Rota: `/api/v1/client/{uuid}`
- Request esperado: sem body
- Response esperada:

```json
{
  "uuid": "3d9f3013-6d80-4ec9-a9e6-2b50cb766f09",
  "name": "Cliente Runner",
  "email": "cliente.runner@foursys.com",
  "cep": "01001000",
  "address": {
    "street": "Praca da Se",
    "cep": "01001-000",
    "state": "SP",
    "city": "Sao Paulo",
    "neighborhood": "Se",
    "service": "open-cep"
  },
  "createDate": "2026-07-06T17:15:00-03:00"
}
```

#### 4. Atualizar cliente

- Metodo: `PUT`
- Rota: `/api/v1/client/{uuid}`
- Request esperado:

```json
{
  "name": "Cliente Runner Atualizado",
  "email": "cliente.atualizado@foursys.com",
  "phone": "11888888888",
  "cep": "01001000"
}
```

- Response esperada:

```json
{
  "uuid": "3d9f3013-6d80-4ec9-a9e6-2b50cb766f09",
  "name": "Cliente Runner Atualizado",
  "email": "cliente.atualizado@foursys.com",
  "cep": "01001000",
  "address": {
    "street": "Praca da Se",
    "cep": "01001-000",
    "state": "SP",
    "city": "Sao Paulo",
    "neighborhood": "Se",
    "service": "open-cep"
  },
  "createDate": "2026-07-06T17:15:00-03:00"
}
```

#### 5. Remover cliente

- Metodo: `DELETE`
- Rota: `/api/v1/client/{uuid}`
- Request esperado: sem body
- Response esperada:

```json
{
  "message": "Client deleted successfully"
}
```

ou status `204 No Content`.

### Produto

#### 1. Criar produto

- Metodo: `POST`
- Rota: `/api/v1/product`
- Request esperado:

```json
{
  "name": "Produto Runner",
  "code": "PRD-001",
  "price": 99.90,
  "createdBy": "api-test-runner",
  "createdTime": "2026-07-06T17:15:00-03:00"
}
```

- Response esperada:

```json
{
  "id": "1",
  "name": "Produto Runner",
  "code": "PRD-001",
  "price": 99.90,
  "createdBy": "api-test-runner",
  "createdTime": "2026-07-06T17:15:00-03:00"
}
```

#### 2. Listar produtos

- Metodo: `GET`
- Rota: `/api/v1/product`
- Request esperado: sem body
- Response esperada:

```json
[
  {
    "id": "1",
    "name": "Produto Runner",
    "code": "PRD-001",
    "price": 99.90,
    "createdBy": "api-test-runner",
    "createdTime": "2026-07-06T17:15:00-03:00"
  }
]
```

#### 3. Buscar produto por id

- Metodo: `GET`
- Rota: `/api/v1/product/{id}`
- Request esperado: sem body
- Response esperada:

```json
{
  "id": "1",
  "name": "Produto Runner",
  "code": "PRD-001",
  "price": 99.90,
  "createdBy": "api-test-runner",
  "createdTime": "2026-07-06T17:15:00-03:00"
}
```

#### 4. Atualizar produto

- Metodo: `PUT`
- Rota: `/api/v1/product/{id}`
- Request esperado:

```json
{
  "name": "Produto Runner Atualizado",
  "code": "PRD-001-UPD",
  "price": 109.90,
  "createdBy": "api-test-runner",
  "createdTime": "2026-07-06T17:20:00-03:00"
}
```

- Response esperada:

```json
{
  "id": "1",
  "name": "Produto Runner Atualizado",
  "code": "PRD-001-UPD",
  "price": 109.90,
  "createdBy": "api-test-runner",
  "createdTime": "2026-07-06T17:20:00-03:00"
}
```

#### 5. Remover produto

- Metodo: `DELETE`
- Rota: `/api/v1/product/{id}`
- Request esperado: sem body
- Response esperada:

```json
{
  "message": "Product deleted successfully"
}
```

ou status `204 No Content`.

## Observacao importante

- Hoje a aplicacao principal possui apenas:
  - `POST /api/v1/client`
  - `GET /api/v1/client`
  - `GET /api/v1/address/{cep}`
- As rotas de produto e parte do CRUD de cliente documentadas acima representam o contrato esperado pela nova aplicacao de teste.
- Se essas rotas ainda nao existirem na API principal, o runner vai registrar `FAIL`, evidenciando o gap entre o comportamento atual e o objetivo esperado.
