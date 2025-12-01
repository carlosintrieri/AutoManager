# 🚀 Início Rápido - AutoBots

## ⚡ Execução em 3 Passos

### 1. Descompacte o arquivo
```bash
unzip autobots-completo.zip
cd autobots
```

### 2. Execute o projeto
```bash
mvn spring-boot:run
```

### 3. Teste a API
Abra o navegador em: http://localhost:8080/clientes

---

## 🧪 Testando Rapidamente

### Usando cURL (copie e cole no terminal):

```bash
# Criar um cliente
curl -X POST http://localhost:8080/clientes \
  -H "Content-Type: application/json" \
  -d '{
    "nome": "João Silva",
    "nomeSocial": "João",
    "dataNascimento": "1990-05-15",
    "documentos": [{"tipo": "CPF", "numero": "123.456.789-00"}],
    "endereco": {
      "estado": "SP",
      "cidade": "São Paulo",
      "bairro": "Centro",
      "rua": "Rua das Flores",
      "numero": "123",
      "codigoPostal": "01234-567"
    },
    "telefones": [{"ddd": "11", "numero": "98765-4321"}]
  }'

# Listar todos os clientes
curl http://localhost:8080/clientes
```

---

## 📊 Acessando o Console H2

1. Acesse: http://localhost:8080/h2-console
2. Configure:
   - **JDBC URL**: `jdbc:h2:mem:autobots`
   - **Username**: `sa`
   - **Password**: (deixe em branco)
3. Clique em "Connect"

Você poderá ver todas as tabelas criadas!

---

## ✅ Checklist de Verificação

- [ ] JDK 17 instalado
- [ ] Maven instalado
- [ ] Projeto descompactado
- [ ] Terminal aberto na pasta do projeto
- [ ] Comando `mvn spring-boot:run` executado
- [ ] Mensagem "Started AutobotsApplication" apareceu
- [ ] API respondendo em http://localhost:8080

---

## 🆘 Problemas Comuns

### Erro: "JAVA_HOME not found"
**Solução:** Configure a variável de ambiente JAVA_HOME apontando para o JDK 17

### Erro: "mvn: command not found"
**Solução:** Instale o Maven ou use: `./mvnw spring-boot:run` (se disponível)

### Erro: "Port 8080 already in use"
**Solução:** Pare o processo na porta 8080 ou altere a porta em `application.properties`:
```properties
server.port=8081
```

---

## 📱 Endpoints Principais

| Recurso | URL |
|---------|-----|
| Clientes | http://localhost:8080/clientes |
| Documentos | http://localhost:8080/documentos |
| Telefones | http://localhost:8080/telefones |
| Endereços | http://localhost:8080/enderecos |
| Console H2 | http://localhost:8080/h2-console |

---

## 📝 Estrutura JSON de Exemplo

```json
{
  "nome": "Maria Santos",
  "nomeSocial": "Maria",
  "dataNascimento": "1985-03-20",
  "documentos": [
    {
      "tipo": "CPF",
      "numero": "987.654.321-00"
    }
  ],
  "endereco": {
    "estado": "RJ",
    "cidade": "Rio de Janeiro",
    "bairro": "Copacabana",
    "rua": "Av. Atlântica",
    "numero": "500",
    "codigoPostal": "22021-000",
    "informacoesAdicionais": "Cobertura"
  },
  "telefones": [
    {
      "ddd": "21",
      "numero": "99999-8888"
    }
  ]
}
```

---

## ✨ Características do Projeto

✅ **100% Funcional** - Sem erros de compilação  
✅ **Sem Lombok** - Código puro Java  
✅ **CRUD Completo** - Create, Read, Update, Delete  
✅ **4 Entidades** - Cliente, Documento, Telefone, Endereço  
✅ **API REST** - Padrão RESTful  
✅ **H2 Database** - Banco em memória  
✅ **Spring Boot** - Framework moderno  
✅ **Arquitetura em Camadas** - Controller → Service → Repository  

---

**Desenvolvido para:** Atividade Prática ATVI  
**Professor:** Dr. Eng. Gerson Penha
