# 🔧 Guia de DEBUG - Senhas e Autenticação

## ⚠️ Se a Senha Não Confere:

### 1️⃣ Deletar o Banco de Dados PostgreSQL

```bash
# Linux/Mac
sudo -u postgres psql -c "DROP DATABASE sistema_perguntas;"

# Windows (se tiver psql instalado)
psql -U postgres -c "DROP DATABASE sistema_perguntas;"
```

Ou via pgAdmin:
- Clique em Databases
- Clique com botão direito em `sistema_perguntas`
- Selecione "Delete/Drop"

### 2️⃣ Limpar Cache do Maven

```bash
mvn clean
```

### 3️⃣ Rebuild e Rode

```bash
mvn clean install -DskipTests
mvn spring-boot:run
```

---

## 🔍 Verificar Senhas no Banco

### URL de Debug:
```
http://localhost:8080/debug/usuarios
```

Isso mostra:
- ✓ Todos os usuários no banco
- ✓ Hash da senha
- ✓ Se a senha "admin123" confere

---

## ✅ Credenciais Corretas

Após reset, use:

| Usuário | Senha |
|---------|-------|
| admin | admin123 |
| user | user123 |
| dev | dev123 |

---

## 🐛 Se Ainda Não Funcionar

1. Cheque os **logs da aplicação** procure por:
   ```
   ✅ Usuários criados:
   ✓ Usuário 'admin' criado
   ✓ Usuário 'user' criado
   ```

2. Acesse `/debug/usuarios` e verifique se as senhas têm `$2a$` (BCrypt format)

3. Se o banco não está criando as tabelas:
   - Verifique se PostgreSQL está rodando
   - Check `spring.jpa.hibernate.ddl-auto=update` em application.properties

---

## 📝 Application.properties Check

Certifique que tem isto:

```properties
# PostgreSQL Database Configuration
spring.datasource.url=jdbc:postgresql://localhost:5432/sistema_perguntas
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
```

---

**Tudo normal agora!** ✅
