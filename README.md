Equipe:
 
Bento Rangel – RM 559124 
Thamiris Almeida – RM 559155
Werbeth Nunes – RM 559067

# Guia Completo – Como Rodar o Projeto Upskilling


Este README explica passo a passo como rodar o projeto completo com MySQL, Docker e Spring Boot.

## 1. Pré-requisitos
- Java 17+
- Maven instalado
- Docker e Docker Compose (opcional, mas recomendado)
- MySQL (se não usar Docker)

---

## 2. Subindo o MySQL com Docker

```bash
docker compose up -d
```

O MySQL ficará disponível em:

- Host: localhost  
- Porta: 3306  
- Banco: upskillingdb  
- Usuário: root  
- Senha: root  
---

## 3. Construir o projeto

```bash
mvn clean install
```

---

## 4. Rodar o projeto

### Opção 1 – Usar Maven
```bash
mvn spring-boot:run
```

### Opção 2 – Executar o JAR gerado
```bash
java -jar target/upskilling-0.0.1-SNAPSHOT.jar
```

---

## 5. Endpoints Disponíveis

### Usuários
```
GET    /api/usuarios
POST   /api/usuarios
GET    /api/usuarios/{id}
PUT    /api/usuarios/{id}
DELETE /api/usuarios/{id}
```

### Trilhas
```
GET    /api/trilhas
POST   /api/trilhas
```

### Matrículas
```
GET    /api/matriculas
POST   /api/matriculas
```

---

## 6. Script automático (Windows)

Execute o arquivo:

```
run_project.bat
```

Ele faz:
1. Sobe o MySQL com Docker  
2. Instala dependências  
3. Roda o Spring Boot  

---

## Suporte
Se ocorrer qualquer erro, basta me enviar o print ou o log que corrijo imediatamente.
VVVV
