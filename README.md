<div align="center">

<img src="https://img.shields.io/badge/FATEC%20SJC-Desenvolvimento%20Web%20III-0055A4?style=for-the-badge&logoColor=white"/>
<img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring%20Boot-3.1.5-6DB33F?style=for-the-badge&logo=springboot&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring%20Security%20%2B%20JWT-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white"/>
<img src="https://img.shields.io/badge/Spring%20HATEOAS-REST%20Level%203-6DB33F?style=for-the-badge&logo=spring&logoColor=white"/>
<img src="https://img.shields.io/badge/H2-7%20Bancos%20Independentes-003B57?style=for-the-badge&logo=h2&logoColor=white"/>
<img src="https://img.shields.io/badge/Microserviços-7%20Serviços-FF6B35?style=for-the-badge"/>

# 🏢 AutoManager
### Sistema Distribuído de Gestão de Lojas Automotivas

*Prof. Dr. Eng. Gerson Penha · FATEC São José dos Campos · 2024*

</div>

---

## 🛠️ Stack Tecnológica

| Camada | Tecnologia | Uso no projeto |
|---|---|---|
| **Linguagem** | Java 17 | Base de todos os 7 microserviços |
| **Framework** | Spring Boot 3.1.5 | REST APIs, DI, configuração |
| **Segurança** | Spring Security 6 + JWT | Autenticação e autorização por perfil |
| **Persistência** | Spring Data JPA + H2 | ORM + 7 bancos em memória independentes |
| **REST Nível 3** | Spring HATEOAS | Links entre recursos nas respostas |
| **Comunicação** | RestTemplate | Chamadas HTTP entre microserviços |
| **Build** | Maven | Gerenciamento de dependências |

---

## 🎯 Sobre o Projeto

Sistema de **microserviços** para grupos automotivos (Toyota e Volkswagen), permitindo que **CIOs e CEOs** monitorem todas as unidades em tempo real via APIs RESTful protegidas por JWT.

**A Loja é o recurso central** — todos os outros recursos pertencem a uma loja. O serviço de Vendas atua como **orquestrador**, agregando dados de múltiplos serviços em uma única resposta.

---

## 🏗️ Arquitetura

```
                      ┌──────────────────┐
                      │  Lojas Service   │ ⭐ CENTRAL
                      │     (8082)       │
                      └────────┬─────────┘
                               │
        ┌──────────────────────┼──────────────────────┐
        │                      │                      │
┌───────▼────────┐  ┌──────────▼─────────┐  ┌────────▼───────┐
│   Clientes     │  │   Funcionários     │  │   Produtos     │
│    (8083)      │  │      (8084)        │  │     (8085)     │
└────────────────┘  └────────────────────┘  └────────────────┘
                               │
                      ┌────────▼─────────┐
                      │     Vendas       │ 🎯 ORQUESTRADOR
                      │     (8086)       │ chama todos os serviços
                      └────────▼─────────┘
                      ┌────────▼─────────┐
                      │    Veículos      │
                      │     (8087)       │
                      └──────────────────┘

┌──────────────────────────────────────────┐
│          Auth Service (8081) — JWT       │
└──────────────────────────────────────────┘
```

| Serviço | Porta | Comunica com |
|---|---|---|
| **Auth** | 8081 | — |
| **Lojas** ⭐ | 8082 | Todos |
| **Clientes** | 8083 | Lojas |
| **Funcionários** | 8084 | Lojas |
| **Produtos** | 8085 | Lojas |
| **Vendas** 🎯 | 8086 | Lojas, Clientes, Funcionários, Veículos |
| **Veículos** | 8087 | Lojas |

---

## 🔐 Autenticação JWT

| Username | Senha | Perfil | Permissões |
|---|---|---|---|
| `admin` | `admin123` | ADMIN | GET, POST, PUT, DELETE |
| `user` | `user123` | USER | Apenas GET |

```bash
# Login — copie o token retornado
curl -X POST http://localhost:8081/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"admin","senha":"admin123"}'

# Use em todas as requisições:
# Authorization: Bearer SEU_TOKEN
```

---

## 🚀 Como Executar

**Pré-requisitos:** Java 17+ e Maven 3.6+

Abra **7 terminais** e execute nesta ordem:

```bash
# 1. Auth (primeiro)
cd auth-service && ./mvnw spring-boot:run

# 2. Lojas (segundo — é o central)
cd lojas-service && ./mvnw spring-boot:run

# 3–7. Demais serviços (qualquer ordem)
cd clientes-service     && ./mvnw spring-boot:run
cd funcionarios-service && ./mvnw spring-boot:run
cd produtos-service     && ./mvnw spring-boot:run
cd vendas-service       && ./mvnw spring-boot:run
cd veiculos-service     && ./mvnw spring-boot:run
```

---

## 📡 Endpoints Principais

### Lojas (8082) — Central + Dashboard

```http
GET    /api/lojas                      # Listar todas
POST   /api/lojas                      # Criar
PUT    /api/lojas/{id}                 # Atualizar
GET    /api/lojas/dashboard            # Dashboard GERAL (agrega todos os serviços)
GET    /api/lojas/{id}/dashboard       # Dashboard de uma loja
```

**Resposta do Dashboard:**
```json
{
  "totalLojas": 2, "totalClientes": 150, "totalFuncionarios": 25,
  "totalProdutos": 500, "totalVendas": 85, "totalVeiculos": 120,
  "faturamentoTotal": 12500000.00,
  "lojas": [{ "id": 1, "nome": "Toyota Moema SP", "faturamento": 8000000.00 }]
}
```

### Demais serviços — padrão `/{lojaId}/recurso`

```http
# Padrão idêntico para: clientes (8083), funcionarios (8084),
#                       produtos (8085), veiculos (8087)
GET    /api/lojas/{lojaId}/{recurso}
POST   /api/lojas/{lojaId}/{recurso}
GET    /api/lojas/{lojaId}/{recurso}/{id}
PUT    /api/lojas/{lojaId}/{recurso}/{id}
DELETE /api/lojas/{lojaId}/{recurso}/{id}
```

### Vendas (8086) — Orquestrador

```http
GET  /api/lojas/{lojaId}/vendas
POST /api/lojas/{lojaId}/vendas
GET  /api/lojas/{lojaId}/vendas/{id}/detalhada   # Agrega loja + cliente + funcionário + veículo
GET  /api/lojas/{lojaId}/vendas/periodo?inicio=X&fim=Y
GET  /api/lojas/{lojaId}/vendas/total
```

**Resposta `/detalhada`:**
```json
{
  "id": 1, "valorTotal": 120000.00, "formaPagamento": "FINANCIAMENTO",
  "loja":        { "id": 1, "nome": "Toyota Moema SP" },
  "cliente":     { "id": 1, "nome": "João Silva" },
  "funcionario": { "id": 2, "nome": "Paulo Vendedor", "cargo": "Vendedor" },
  "veiculo":     { "id": 1, "modelo": "Corolla XEI 2.0", "placa": "ABC1D23" }
}
```

### HATEOAS — todas as respostas incluem links

```json
{
  "id": 1, "nome": "João Silva",
  "_links": {
    "self": { "href": "/api/lojas/1/clientes/1" },
    "loja": { "href": "/api/lojas/1" }
  }
}
```

---

## 📝 Exemplos de Requisições

> **Ordem recomendada para popular:** Loja → Cliente + Funcionário + Veículo → Venda

---

### 🏢 Loja

**POST** `http://localhost:8082/api/lojas`

```json
{
  "nome": "Toyota Vila Mariana",
  "cnpj": "10.234.567/0001-89",
  "endereco": "Av. Domingos de Morais, 2500",
  "cidade": "São Paulo",
  "estado": "SP",
  "telefone": "(11) 3456-7890",
  "email": "vilamariana@toyota.com.br",
  "ativa": true
}
```

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "nome": "Toyota Vila Mariana",
  "cnpj": "10.234.567/0001-89",
  "endereco": "Av. Domingos de Morais, 2500",
  "cidade": "São Paulo",
  "estado": "SP",
  "telefone": "(11) 3456-7890",
  "email": "vilamariana@toyota.com.br",
  "ativa": true,
  "_links": {
    "self": { "href": "/api/lojas/1" },
    "dashboard": { "href": "/api/lojas/1/dashboard" }
  }
}
```

---

### 👤 Cliente

**POST** `http://localhost:8083/api/lojas/1/clientes`

```json
{
  "nome": "Maria Silva",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "email": "maria@email.com",
  "endereco": "Rua das Flores, 123",
  "cidade": "São Paulo",
  "estado": "SP",
  "ativo": true
}
```

> `lojaId` é preenchido automaticamente pela URL.

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "nome": "Maria Silva",
  "cpf": "123.456.789-00",
  "telefone": "(11) 98765-4321",
  "email": "maria@email.com",
  "endereco": "Rua das Flores, 123",
  "cidade": "São Paulo",
  "estado": "SP",
  "ativo": true,
  "lojaId": 1,
  "_links": {
    "self": { "href": "/api/lojas/1/clientes/1" },
    "loja": { "href": "/api/lojas/1" }
  }
}
```

---

### 👨‍💼 Funcionário

**POST** `http://localhost:8084/api/lojas/1/funcionarios`

```json
{
  "nome": "Carlos Eduardo Silva",
  "cpf": "987.654.321-00",
  "email": "carlos.silva@toyota.com.br",
  "telefone": "(11) 91234-5678",
  "cargo": "Gerente de Vendas",
  "salario": 8500.00,
  "dataAdmissao": "2020-03-15",
  "ativo": true
}
```

> `lojaId` é preenchido automaticamente pela URL.

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "nome": "Carlos Eduardo Silva",
  "cpf": "987.654.321-00",
  "email": "carlos.silva@toyota.com.br",
  "telefone": "(11) 91234-5678",
  "cargo": "Gerente de Vendas",
  "salario": 8500.00,
  "dataAdmissao": "2020-03-15",
  "ativo": true,
  "lojaId": 1,
  "_links": {
    "self": { "href": "/api/lojas/1/funcionarios/1" },
    "loja": { "href": "/api/lojas/1" }
  }
}
```

---

### 📦 Produto

**POST** `http://localhost:8085/api/lojas/1/produtos`

```json
{
  "nome": "Óleo Motor Sintético 5W30",
  "descricao": "Óleo sintético de alta performance para motores modernos",
  "categoria": "Lubrificantes",
  "fabricante": "Mobil",
  "preco": 89.90,
  "quantidadeEstoque": 150,
  "ativo": true
}
```

> `lojaId` é preenchido automaticamente pela URL.

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "nome": "Óleo Motor Sintético 5W30",
  "descricao": "Óleo sintético de alta performance para motores modernos",
  "categoria": "Lubrificantes",
  "fabricante": "Mobil",
  "preco": 89.90,
  "quantidadeEstoque": 150,
  "ativo": true,
  "lojaId": 1,
  "_links": {
    "self": { "href": "/api/lojas/1/produtos/1" },
    "loja": { "href": "/api/lojas/1" }
  }
}
```

---

### 🚗 Veículo

**POST** `http://localhost:8087/api/lojas/1/veiculos`

```json
{
  "marca": "Toyota",
  "modelo": "Corolla XEI 2.0 Flex Automático",
  "placa": "ABC-1D23",
  "chassi": "9BWZZZ377VT004251",
  "cor": "Prata Celestial",
  "tipo": "Sedan",
  "combustivel": "Flex",
  "status": "DISPONIVEL",
  "ano": 2024,
  "quilometragem": 0,
  "preco": 145000.00
}
```

> `lojaId` é preenchido automaticamente pela URL.  
> `status` aceita: `DISPONIVEL` · `VENDIDO` · `RESERVADO` · `MANUTENCAO`

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "marca": "Toyota",
  "modelo": "Corolla XEI 2.0 Flex Automático",
  "placa": "ABC-1D23",
  "chassi": "9BWZZZ377VT004251",
  "cor": "Prata Celestial",
  "tipo": "Sedan",
  "combustivel": "Flex",
  "status": "DISPONIVEL",
  "ano": 2024,
  "quilometragem": 0,
  "preco": 145000.00,
  "lojaId": 1,
  "_links": {
    "self": { "href": "/api/lojas/1/veiculos/1" },
    "loja": { "href": "/api/lojas/1" }
  }
}
```

---

### 💰 Venda

**POST** `http://localhost:8086/api/lojas/1/vendas`

```json
{
  "clienteId": 1,
  "funcionarioId": 1,
  "veiculoId": 1,
  "valorTotal": 145000.00,
  "formaPagamento": "FINANCIAMENTO",
  "status": "CONCLUIDA",
  "dataVenda": "2024-12-10",
  "observacoes": "Financiamento 60x, entrada de 30%."
}
```

> `lojaId` é preenchido automaticamente pela URL.  
> `formaPagamento` aceita: `DINHEIRO` · `CARTAO` · `FINANCIAMENTO` · `PIX`  
> `status` aceita: `PENDENTE` · `CONCLUIDA` · `CANCELADA`

**Resposta `201 Created`:**
```json
{
  "id": 1,
  "clienteId": 1,
  "funcionarioId": 1,
  "veiculoId": 1,
  "lojaId": 1,
  "valorTotal": 145000.00,
  "formaPagamento": "FINANCIAMENTO",
  "status": "CONCLUIDA",
  "dataVenda": "2024-12-10",
  "observacoes": "Financiamento 60x, entrada de 30%.",
  "_links": {
    "self":      { "href": "/api/lojas/1/vendas/1" },
    "detalhada": { "href": "/api/lojas/1/vendas/1/detalhada" },
    "loja":      { "href": "/api/lojas/1" }
  }
}
```

**GET** `/api/lojas/1/vendas/1/detalhada` — orquestração completa:
```json
{
  "id": 1,
  "valorTotal": 145000.00,
  "formaPagamento": "FINANCIAMENTO",
  "status": "CONCLUIDA",
  "dataVenda": "2024-12-10",
  "loja":        { "id": 1, "nome": "Toyota Vila Mariana", "cidade": "São Paulo" },
  "cliente":     { "id": 1, "nome": "Maria Silva", "cpf": "123.456.789-00" },
  "funcionario": { "id": 1, "nome": "Carlos Eduardo Silva", "cargo": "Gerente de Vendas" },
  "veiculo":     { "id": 1, "modelo": "Corolla XEI 2.0 Flex Automático", "placa": "ABC-1D23", "preco": 145000.00 }
}
```

---

## 🗄️ Bancos H2 (um por serviço)

| Serviço | Console | JDBC URL |
|---|---|---|
| Auth | :8081/h2-console | `jdbc:h2:mem:auth_db` |
| Lojas | :8082/h2-console | `jdbc:h2:mem:lojas_db` |
| Clientes | :8083/h2-console | `jdbc:h2:mem:clientes_db` |
| Funcionários | :8084/h2-console | `jdbc:h2:mem:funcionarios_db` |
| Produtos | :8085/h2-console | `jdbc:h2:mem:produtos_db` |
| Vendas | :8086/h2-console | `jdbc:h2:mem:vendas_db` |
| Veículos | :8087/h2-console | `jdbc:h2:mem:veiculos_db` |

**Acesso:** User: `sa` | Password: *(vazio)*

---

## 📁 Estrutura

```
automanager-final/
├── auth-service/
├── lojas-service/          ⭐ central
├── clientes-service/
├── funcionarios-service/
├── produtos-service/
├── vendas-service/         🎯 orquestrador
├── veiculos-service/
└── README.md
```

---

<div align="center">

Desenvolvido com ❤️ para **FATEC São José dos Campos**

</div>>
