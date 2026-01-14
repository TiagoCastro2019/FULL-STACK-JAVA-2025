# 🎯 Full-Stack Web Apps, 100% Java - Passos da Demonstração

Este guia descreve como recriar a demonstração de desenvolvimento de aplicações web full-stack usando **apenas Java**, com **Vaadin 24**, **Spring Boot 3.5** e **Spring AI**.

---

## 📋 Pré-requisitos

- **Java 21** (ou superior)
- **Maven 3.9+**
- **IDE**: IntelliJ IDEA, VS Code com extensões Java, ou Eclipse
- **Chave API OpenAI** (para a funcionalidade de AI Chat)

---

## 🚀 Passo 1: Criar o Projeto Base

### 1.1 Aceder ao Spring Initializr
1. Vá para [start.spring.io](https://start.spring.io)
2. Configure:
   - **Project**: Maven
   - **Language**: Java
   - **Spring Boot**: 3.5.0
   - **Group**: `com.example`
   - **Artifact**: `vaadin-flow-demo`
   - **Java**: 21

   ou buscar o repositorio em 
   https://github.com/TiagoCastro2019/FULL-STACK-JAVA-2025

### 1.2 Adicionar Dependências
- **Spring Data JPA**
- **H2 Database**
- **Spring Boot DevTools**
- **Vaadin** (adicionar manualmente)
- **Spring AI OpenAI** (adicionar manualmente)

### 1.3 Gerar e Descarregar
Clique em "Generate" e extraia o projeto.

---

## 📦 Passo 2: Configurar o pom.xml

Adicione as seguintes dependências e configurações ao `pom.xml`:

```xml
<properties>
    <java.version>21</java.version>
    <spring-ai.version>1.0.0</spring-ai.version>
    <vaadin.version>24.5.5</vaadin.version>
</properties>

<dependencies>
    <!-- Spring Boot -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-starter-data-jpa</artifactId>
    </dependency>
    
    <!-- Vaadin -->
    <dependency>
        <groupId>com.vaadin</groupId>
        <artifactId>vaadin-spring-boot-starter</artifactId>
    </dependency>
    
    <!-- Spring AI -->
    <dependency>
        <groupId>org.springframework.ai</groupId>
        <artifactId>spring-ai-starter-model-openai</artifactId>
    </dependency>

    <!-- DevTools -->
    <dependency>
        <groupId>org.springframework.boot</groupId>
        <artifactId>spring-boot-devtools</artifactId>
        <scope>runtime</scope>
        <optional>true</optional>
    </dependency>
    
    <!-- H2 Database -->
    <dependency>
        <groupId>com.h2database</groupId>
        <artifactId>h2</artifactId>
        <scope>runtime</scope>
    </dependency>
</dependencies>

<dependencyManagement>
    <dependencies>
        <!-- Vaadin BOM -->
        <dependency>
            <groupId>com.vaadin</groupId>
            <artifactId>vaadin-bom</artifactId>
            <version>${vaadin.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
        <!-- Spring AI BOM -->
        <dependency>
            <groupId>org.springframework.ai</groupId>
            <artifactId>spring-ai-bom</artifactId>
            <version>${spring-ai.version}</version>
            <type>pom</type>
            <scope>import</scope>
        </dependency>
    </dependencies>
</dependencyManagement>
```

---

## ⚙️ Passo 3: Configurar application.properties

```properties
spring.application.name=demo
spring.ai.openai.api-key=${OPENAI_API_KEY} ou instalar o Ollama
opensource (opcional)
```

---

## ▶️ Executar a Aplicação

### Opção A: Via Terminal/Maven
```bash
# Definir a chave API (PowerShell)
$env:OPENAI_API_KEY="sua-chave-api-aqui"

# Executar
mvn spring-boot:run
```

### Opção B: Via Maven Wrapper
```bash
# Windows
set OPENAI_API_KEY=sua-chave-api-aqui
.\mvnw spring-boot:run

# Linux/Mac
export OPENAI_API_KEY=sua-chave-api-aqui
./mvnw spring-boot:run
```

### Opção C: Via IDE
1. Configure a variável de ambiente `OPENAI_API_KEY` nas configurações de run
2. Execute a classe `DemoApplication`

---

## 🌐 Passo 10: Testar a Aplicação

1. Aceda a **http://localhost:8080**
2. **Página de Contactos** (rota `/`):
   - Veja a lista de 100 contactos gerados
   - Clique num contacto para editar
   - Altere os dados e clique "Save"
   
3. **Página AI Chat** (rota `/ai-chat`):
   - Clique em "AI Chat" no menu lateral
   - Digite uma pergunta (ex: "Explica o que é Java")
   - Observe a resposta em streaming

---

## Tecnologias

### 1. **100% Java, Zero JavaScript**
- Toda a UI é construída em Java puro
- Vaadin compila para componentes web nativos
- Sem necessidade de escrever HTML, CSS ou JavaScript

### 2. **Spring Data JPA + H2**
- Repositório com uma linha de código
- Base de dados em memória para demos
- Validação automática com Bean Validation

### 3. **Vaadin Components**
- `Grid` para tabelas interativas
- `FormLayout` + `Binder` para formulários
- `AppLayout` para estrutura de aplicação
- `RouterLink` para navegação SPA

### 4. **Spring AI Streaming**
- Integração simples com OpenAI
- Respostas em tempo real (streaming)
- `@Push` para atualização do cliente

### 5. **Developer Experience**
- Hot reload com DevTools
- Injeção de dependências automática
- Configuração mínima

---

## 📁 Estrutura Final do Projeto

```
src/main/java/com/example/demo/
├── DemoApplication.java          # Classe principal (@Push)
├── data/
│   ├── Contact.java              # Entidade JPA
│   ├── ContactRepository.java    # Repository Spring Data
│   └── DbInit.java               # Inicialização de dados
└── ui/
    ├── MainLayout.java           # Layout principal com menu
    ├── ContactsView.java         # View CRUD de contactos
    └── AiChatView.java           # View de chat com AI
```

## 🔗 Recursos Adicionais

- [Vaadin Documentation](https://vaadin.com/docs)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot)
- [Spring AI Documentation](https://docs.spring.io/spring-ai)
- [Spring Initializr](https://start.spring.io)

---


