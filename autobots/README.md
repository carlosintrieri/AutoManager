# AutoBots - Sistema de Gestão para Manutenção Veicular

Sistema desenvolvido em Java com Spring Boot para gestão de lojas especializadas em manutenção veicular e vendas de autopeças.

## 🚀 Como Executar

```bash
cd autobots
mvn spring-boot:run
```

Acesse: http://localhost:8080

## IMPORTANTE: cd autobots
## Só assim rodar mvn spring-boot:run

---

## 📋 Endpoints com Exemplos

### 🔷 CLIENTES

#### ✅ POST - Criar Cliente
**URL:** `http://localhost:8080/clientes`

```json
{
  "nome": "João Silva",
  "nomeSocial": "João",
  "dataNascimento": "1990-05-15",
  "documentos": [
    {
      "tipo": "CPF",
      "numero": "123.456.789-00"
    },
    {
      "tipo": "RG",
      "numero": "12.345.678-9"
    }
  ],
  "endereco": {
    "estado": "SP",
    "cidade": "São Paulo",
    "bairro": "Centro",
    "rua": "Rua das Flores",
    "numero": "123",
    "codigoPostal": "01234-567",
    "informacoesAdicionais": "Apto 45"
  },
  "telefones": [
    {
      "ddd": "11",
      "numero": "98765-4321"
    },
    {
      "ddd": "11",
      "numero": "3456-7890"
    }
  ]
}
```

#### 📋 GET - Listar Todos os Clientes
**URL:** `http://localhost:8080/clientes`

#### 🔍 GET - Buscar Cliente por ID
**URL:** `http://localhost:8080/clientes/1`

#### ✏️ PUT - Atualizar Cliente
**URL:** `http://localhost:8080/clientes/1`

```json
{
  "nome": "João Pedro Silva",
  "nomeSocial": "João Pedro",
  "dataNascimento": "1990-05-15",
  "documentos": [
    {
      "tipo": "CPF",
      "numero": "111.222.333-44"
    }
  ],
  "endereco": {
    "estado": "SP",
    "cidade": "São Paulo",
    "bairro": "Vila Mariana",
    "rua": "Rua Nova",
    "numero": "456",
    "codigoPostal": "04567-890"
  },
  "telefones": [
    {
      "ddd": "11",
      "numero": "91234-5678"
    }
  ]
}
```

#### 🗑️ DELETE - Excluir Cliente
**URL:** `http://localhost:8080/clientes/1`

---

### 🔶 DOCUMENTOS

#### ✅ POST - Criar Documento
**URL:** `http://localhost:8080/documentos`

```json
{
  "tipo": "CNH",
  "numero": "12345678901"
}
```

#### 📋 GET - Listar Todos os Documentos
**URL:** `http://localhost:8080/documentos`

#### 🔍 GET - Buscar Documento por ID
**URL:** `http://localhost:8080/documentos/1`

#### ✏️ PUT - Atualizar Documento
**URL:** `http://localhost:8080/documentos/1`

```json
{
  "tipo": "CPF",
  "numero": "999.888.777-66"
}
```

#### 🗑️ DELETE - Excluir Documento
**URL:** `http://localhost:8080/documentos/1`

---

### 🔷 TELEFONES

#### ✅ POST - Criar Telefone
**URL:** `http://localhost:8080/telefones`

```json
{
  "ddd": "21",
  "numero": "99999-8888"
}
```

#### 📋 GET - Listar Todos os Telefones
**URL:** `http://localhost:8080/telefones`

#### 🔍 GET - Buscar Telefone por ID
**URL:** `http://localhost:8080/telefones/1`

#### ✏️ PUT - Atualizar Telefone
**URL:** `http://localhost:8080/telefones/1`

```json
{
  "ddd": "11",
  "numero": "91234-5678"
}
```

#### 🗑️ DELETE - Excluir Telefone
**URL:** `http://localhost:8080/telefones/1`

---

### 🔶 ENDEREÇOS

#### ✅ POST - Criar Endereço
**URL:** `http://localhost:8080/enderecos`

```json
{
  "estado": "RJ",
  "cidade": "Rio de Janeiro",
  "bairro": "Copacabana",
  "rua": "Avenida Atlântica",
  "numero": "500",
  "codigoPostal": "22021-000",
  "informacoesAdicionais": "Próximo ao posto 6"
}
```

#### 📋 GET - Listar Todos os Endereços
**URL:** `http://localhost:8080/enderecos`

#### 🔍 GET - Buscar Endereço por ID
**URL:** `http://localhost:8080/enderecos/1`

#### ✏️ PUT - Atualizar Endereço
**URL:** `http://localhost:8080/enderecos/1`

```json
{
  "estado": "SP",
  "cidade": "São Paulo",
  "bairro": "Jardins",
  "rua": "Rua Augusta",
  "numero": "1000",
  "codigoPostal": "01304-001",
  "informacoesAdicionais": "Esquina com a Rua Haddock Lobo"
}
```

#### 🗑️ DELETE - Excluir Endereço
**URL:** `http://localhost:8080/enderecos/1`

---

## 📊 Resumo dos Endpoints

| Recurso | Criar (POST) | Listar (GET) | Buscar (GET) | Atualizar (PUT) | Deletar (DELETE) |
|---------|--------------|--------------|--------------|-----------------|------------------|
| **Clientes** | `/clientes` | `/clientes` | `/clientes/{id}` | `/clientes/{id}` | `/clientes/{id}` |
| **Documentos** | `/documentos` | `/documentos` | `/documentos/{id}` | `/documentos/{id}` | `/documentos/{id}` |
| **Telefones** | `/telefones` | `/telefones` | `/telefones/{id}` | `/telefones/{id}` | `/telefones/{id}` |
| **Endereços** | `/enderecos` | `/enderecos` | `/enderecos/{id}` | `/enderecos/{id}` | `/enderecos/{id}` |

---

## 🛠️ Como Testar (Postman/Insomnia/Thunder Client)

### Para Criar (POST) ou Atualizar (PUT):

1. **Método:** POST ou PUT
2. **URL:** Cole a URL do endpoint desejado
3. **Headers:** 
   - Key: `Content-Type`
   - Value: `application/json`
4. **Body:** 
   - Selecione "raw" 
   - Selecione "JSON"
   - Cole o JSON correspondente
5. **Clique em Send**

### Para Listar (GET), Buscar (GET) ou Deletar (DELETE):

1. **Método:** GET ou DELETE
2. **URL:** Cole a URL do endpoint desejado
3. **Clique em Send**

---

## 🌐 Testar no Navegador (GET apenas)

Você pode testar os endpoints GET diretamente no navegador:

- **Listar Clientes:** http://localhost:8080/clientes
- **Buscar Cliente 1:** http://localhost:8080/clientes/1
- **Listar Documentos:** http://localhost:8080/documentos
- **Listar Telefones:** http://localhost:8080/telefones
- **Listar Endereços:** http://localhost:8080/enderecos

---

## 📊 Console H2 (Banco de Dados)

**URL:** http://localhost:8080/h2-console

**Configuração:**
- **JDBC URL:** `jdbc:h2:mem:autobots`
- **Username:** `sa`
- **Password:** (deixe vazio)

**SQLs Úteis:**
```sql
-- Ver todos os clientes
SELECT * FROM CLIENTE;

-- Ver todos os documentos
SELECT * FROM DOCUMENTO;

-- Ver todos os telefones
SELECT * FROM TELEFONE;

-- Ver todos os endereços
SELECT * FROM ENDERECO;

-- Ver cliente com documentos
SELECT c.NOME, d.TIPO, d.NUMERO 
FROM CLIENTE c 
LEFT JOIN DOCUMENTO d ON d.CLIENTE_ID = c.ID;

-- Ver cliente com telefones
SELECT c.NOME, t.DDD, t.NUMERO 
FROM CLIENTE c 
LEFT JOIN TELEFONE t ON t.CLIENTE_ID = c.ID;
```

---

## ✅ Fluxo de Teste Completo

### 1. Criar um Cliente Completo
```
POST http://localhost:8080/clientes
(Use o JSON de exemplo acima)
```

### 2. Listar Todos os Clientes
```
GET http://localhost:8080/clientes
```

### 3. Buscar o Cliente Criado
```
GET http://localhost:8080/clientes/1
```

### 4. Criar um Documento Avulso
```
POST http://localhost:8080/documentos
{
  "tipo": "CNH",
  "numero": "12345678901"
}
```

### 5. Criar um Telefone Avulso
```
POST http://localhost:8080/telefones
{
  "ddd": "21",
  "numero": "99999-8888"
}
```

### 6. Criar um Endereço Avulso
```
POST http://localhost:8080/enderecos
{
  "estado": "RJ",
  "cidade": "Rio de Janeiro",
  "bairro": "Copacabana",
  "rua": "Avenida Atlântica",
  "numero": "500",
  "codigoPostal": "22021-000",
  "informacoesAdicionais": "Próximo ao posto 6"
}
```

### 7. Atualizar o Cliente
```
PUT http://localhost:8080/clientes/1
(Use o JSON de atualização de exemplo)
```

### 8. Deletar o Cliente
```
DELETE http://localhost:8080/clientes/1
```

---

## 🎯 Exemplos de cURL (Terminal/CMD)

### Criar Cliente
```bash
curl -X POST http://localhost:8080/clientes -H "Content-Type: application/json" -d "{\"nome\":\"João Silva\",\"nomeSocial\":\"João\",\"dataNascimento\":\"1990-05-15\",\"documentos\":[{\"tipo\":\"CPF\",\"numero\":\"123.456.789-00\"}],\"endereco\":{\"estado\":\"SP\",\"cidade\":\"São Paulo\",\"bairro\":\"Centro\",\"rua\":\"Rua das Flores\",\"numero\":\"123\",\"codigoPostal\":\"01234-567\"},\"telefones\":[{\"ddd\":\"11\",\"numero\":\"98765-4321\"}]}"
```

### Criar Documento
```bash
curl -X POST http://localhost:8080/documentos -H "Content-Type: application/json" -d "{\"tipo\":\"CNH\",\"numero\":\"12345678901\"}"
```

### Criar Telefone
```bash
curl -X POST http://localhost:8080/telefones -H "Content-Type: application/json" -d "{\"ddd\":\"21\",\"numero\":\"99999-8888\"}"
```

### Criar Endereço
```bash
curl -X POST http://localhost:8080/enderecos -H "Content-Type: application/json" -d "{\"estado\":\"RJ\",\"cidade\":\"Rio de Janeiro\",\"bairro\":\"Copacabana\",\"rua\":\"Avenida Atlântica\",\"numero\":\"500\",\"codigoPostal\":\"22021-000\"}"
```

### Listar Clientes
```bash
curl http://localhost:8080/clientes
```

### Deletar Cliente
```bash
curl -X DELETE http://localhost:8080/clientes/1
```

---

## 🔧 Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA**
- **H2 Database** (em memória)
- **Maven**

## 🏗️ Arquitetura

- **Camada de Controle (controle/)**: Controllers REST
- **Camada de Serviço (servico/)**: Regras de negócio
- **Camada de Repositório (repositorio/)**: Acesso ao banco de dados
- **Camada de Modelo (modelo/)**: Entidades JPA

---

**Desenvolvido para:** Atividade Prática ATVI  
**Professor:** Dr. Eng. Gerson Penha