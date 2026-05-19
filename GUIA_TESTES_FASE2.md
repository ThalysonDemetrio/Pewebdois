# 🚀 GUIA DE TESTE - FASE 2

## ⚡ Para Rodar a Aplicação

### Terminal (na pasta do projeto):
```bash
mvn spring-boot:run
```

Ou se preferir Maven com build:
```bash
mvn clean install
mvn spring-boot:run
```

---

## 📱 URLs para Testar

### Home & Login
- **Login**: http://localhost:8080/login
- **Home**: http://localhost:8080/home

### Credenciais de Teste:
| Usuário | Senha |
|---------|-------|
| admin | admin123 |
| user | user123 |

### Funcionalidades
- **Listar Corridas**: http://localhost:8080/corridas
- **Detalhes Corrida**: http://localhost:8080/corridas/1
- **Admin - Gerenciar**: http://localhost:8080/admin/corridas
- **Criar Nova Corrida**: http://localhost:8080/admin/corridas/nova
- **Editar Corrida**: http://localhost:8080/admin/corridas/1/editar

---

## ✅ Fluxo de Teste Fase 2

### 1️⃣ Login
- Acesse: http://localhost:8080/login
- Use: `admin` / `admin123`
- Verify: Redireciona para `/home`

### 2️⃣ Ver Corridas
- Clique em "⚡ Ver Corridas"
- Deve listar 5 corridas de exemplo
- Cards com: Título, Perguntas, Tempo, Status

### 3️⃣ Detalhes da Corrida
- Clique em "📋 Detalhes"
- Mostre: Título completo, descrição, info calculada
- Tempo por pergunta deve aparecer

### 4️⃣ Admin - CRUD
- Clique em "🔧 Admin"
- **Criar**: Clique em "➕ Nova Corrida", preencha form
- **Editar**: Clique "✏️ Edit", modifique e salve
- **Ativar/Desativar**: Botões na tabela funcionam
- **Deletar**: Clique "🗑️", confirme e pronto

### 5️⃣ Logout
- Clique em "Sair"
- Deve voltar para login

---

## 📊 Banco de Dados

Primeira vez que roda, cria automaticamente:
- Tabela `corridas`
- Insere 5 corridas de exemplo

Para resetar (deletar dados), delete o banco PostgreSQL e rode novamente.

---

## 🔧 Tecnologias Stack

✅ Spring Boot 4.0.5
✅ Spring Security (Login)
✅ Spring Data JPA (PostgreSQL)
✅ Thymeleaf (Templates)
✅ Tailwind CSS (Styling)
✅ Lombok (Getters/Setters)

---

## 🎯 O que foi feito

### FASE 1 ✅
- ✓ Login funcionando
- ✓ Sessão ativa
- ✓ Interceptor bloqueando rotas

### FASE 2 ✅
- ✓ Entidade Corrida (JPA)
- ✓ Repository + Service
- ✓ Listar corridas (público)
- ✓ Detalhes corrida
- ✓ CRUD admin
- ✓ Dados sementes
- ✓ UI com Tailwind

### FASE 3 (Próxima)
- □ Entidade Pergunta
- □ Fluxo "Jogar Corrida"
- □ Validação de respostas
- □ Contador de tempo
- □ Flash messages

---

## 💡 Troubleshooting

**Erro de compilação?**
```bash
mvn clean compile
```

**Porta já em uso?**
```bash
# Mudar porta no application.properties
server.port=8081
```

**Erro de PostgreSQL?**
- Certifique que PostgreSQL está rodando
- Database `sistema_perguntas` será criado automaticamente
- Usuário: postgres / postgres

**Limpar cache?**
```bash
mvn clean
```

---

**Tudo pronto para rodar!** 🎉
