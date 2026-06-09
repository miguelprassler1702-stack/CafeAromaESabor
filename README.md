# ☕ Café Aroma e Sabor - Sistema de Gerenciamento

## 📋 Descrição do Projeto
Sistema de gerenciamento completo desenvolvido com Spring Boot 4.0.6 para a cafeteria "Café Aroma e Sabor". O projeto oferece funcionalidades para controle de produtos, estoque, usuários e autenticação, utilizando padrão MVC com Thymeleaf.

## 🛠️ Tecnologias Utilizadas
- **Spring Boot**: 4.0.6
- **Java**: 17+
- **Build Tool**: Gradle 9.4.1
- **Template Engine**: Thymeleaf
- **Segurança**: Spring Security
- **Banco de Dados**: MySQL / H2 (desenvolvimento)
- **ORM**: Spring Data JPA
- **Validação**: Spring Validation
- **Lombok**: Para redução de código boilerplate

## 📦 Dependências do Projeto
```gradle
- spring-boot-starter-web
- spring-boot-starter-data-jpa
- spring-boot-starter-thymeleaf
- spring-boot-starter-validation
- spring-boot-starter-security
- thymeleaf-extras-springsecurity6
- projectlombok/lombok
- mysql-connector-j
- h2database
```

## ⚡ Funcionalidades do Sistema

### 🔐 Autenticação e Segurança
- Sistema de login com Spring Security
- Controle de acesso baseado em perfis (ADMIN e FUNCIONARIO)
- Proteção de rotas sensíveis
- Gerenciamento de sessão de usuários

### 👥 Gerenciamento de Usuários
- Cadastro de usuários com diferentes perfis
- Campos: username, senha, nome, email, tipo (ADMIN/FUNCIONARIO)
- Status de ativo/inativo
- Autenticação e autorização por perfil

### 📦 Gerenciamento de Produtos
- **Listagem de produtos**: Visualização completa do catálogo
- **Cadastro de produtos**: Formulário para inserir novos produtos
  - Nome do produto
  - Descrição detalhada
  - Preço (com precisão de 2 casas decimais)
  - Quantidade em estoque
  - Status (ativo/inativo)
- **Edição de produtos**: Atualização de informações existentes
- **Exclusão de produtos**: Remoção de produtos do catálogo
- **Validações**: Campos obrigatórios e formato de dados

### 📊 Controle de Estoque
- **Movimentação de estoque**: Registro de entradas e saídas
- **Tipos de movimentação**:
  - ENTRADA: Adição de produtos ao estoque
  - SAIDA: Retirada de produtos do estoque
- **Histórico de movimentações**:
  - Data e hora da movimentação
  - Produto movimentado
  - Usuário responsável
  - Quantidade
  - Tipo de movimentação
  - Observações adicionais
- **Atualização automática**: Quantidade em estoque é atualizada automaticamente
- **Validação de estoque**: Impede saídas maiores que a quantidade disponível
- **Rastreabilidade**: Todas as movimentações são registradas com usuário e timestamp

### 🏠 Interface do Sistema
- **Página inicial (Home)**: Dashboard com acesso rápido às funcionalidades
- **Página de login**: Autenticação de usuários
- **Navegação intuitiva**: Menu de navegação entre módulos
- **Design responsivo**: Interface adaptável a diferentes dispositivos
- **Tema personalizado**: Paleta de cores inspirada em café (tons de marrom)

## 🚀 Como Executar o Projeto

### Pré-requisitos
- Java 17 ou superior instalado
- Gradle 9.4.1 (ou deixar o projeto baixar automaticamente)
- (Opcional) MySQL para configurar o banco de dados

### Passos para Executar

1. **Descompacte o arquivo ZIP**
   ```bash
   unzip CafeAromaESabor.zip
   cd CafeAromaESabor
   ```

2. **Execute o servidor Spring Boot**
   
   **No Windows (PowerShell):**
   ```powershell
   .\gradlew bootRun
   ```
   
   **No Linux/Mac:**
   ```bash
   ./gradlew bootRun
   ```
   
   Ou compile e execute o JAR:
   ```bash
   ./gradlew build -x test
   java -jar build/libs/CafeAromaESabor-0.0.1-SNAPSHOT.jar
   ```

3. **Acesse a aplicação**
   - Abra o navegador e acesse: `http://localhost:8080`

## 🗂️ Estrutura de Rotas Implementadas

### Login
- **GET** `/login` - Página de login

### Home
- **GET** `/home` - Página inicial do sistema
- **GET** `/` - Redireciona para `/home`

### Produtos
- **GET** `/produto` - Listagem de produtos
- **GET** `/produto/form-inserir` - Formulário para inserir novo produto
- **POST** `/produto/inserir` - Endpoint para inserir produto
- **GET** `/produto/form-alterar` - Formulário para alterar produto
- **POST** `/produto/alterar` - Endpoint para alterar produto

### Estoque
- **GET** `/estoque` - Página de movimentação de estoque
- **POST** `/estoque/registrar-movimentacao` - Registrar entrada/saída de estoque

## 📁 Estrutura do Projeto

```
CafeAromaESabor/
├── src/
│   ├── main/
│   │   ├── java/org/example/cafearomaesabor/
│   │   │   ├── CafeAromaESaborApplication.java
│   │   │   ├── config/
│   │   │   │   └── SecurityConfig.java
│   │   │   ├── controller/
│   │   │   │   ├── LoginController.java
│   │   │   │   ├── HomeController.java
│   │   │   │   ├── ProdutoController.java
│   │   │   │   └── EstoqueController.java
│   │   │   ├── model/
│   │   │   │   ├── Produto.java
│   │   │   │   ├── Usuario.java
│   │   │   │   └── MovimentacaoEstoque.java
│   │   │   └── repository/
│   │   │       ├── ProdutoRepository.java
│   │   │       ├── UsuarioRepository.java
│   │   │       └── MovimentacaoEstoqueRepository.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── templates/
│   │           ├── login.html
│   │           ├── home.html
│   │           ├── produto/
│   │           │   ├── listagem.html
│   │           │   ├── form-inserir.html
│   │           │   └── form-alterar.html
│   │           └── estoque/
│   │               └── movimentacao.html
│   └── test/...
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
├── README.md
└── HELP.md
```

## ⚙️ Configuração do Banco de Dados

Para conectar a um banco MySQL, descomente as linhas de configuração no arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cafe_aroma_sabor
spring.datasource.username=root
spring.datasource.password=sua_senha
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQL8Dialect
```

## 📝 Arquitetura e Componentes

### 🎯 Models (Entidades JPA)

#### Produto
- `id`: Identificador único (Long)
- `nome`: Nome do produto (String, máx. 100 caracteres)
- `descricao`: Descrição detalhada (TEXT)
- `preco`: Preço do produto (BigDecimal, precisão 10,2)
- `quantidadeEstoque`: Quantidade disponível (Integer)
- `ativo`: Status do produto (Boolean)

#### Usuario
- `id`: Identificador único (Long)
- `username`: Nome de usuário único (String, máx. 50 caracteres)
- `senha`: Senha criptografada (String)
- `nome`: Nome completo (String, máx. 100 caracteres)
- `email`: Email do usuário (String, máx. 100 caracteres)
- `tipo`: Tipo de usuário - ADMIN ou FUNCIONARIO (Enum)
- `ativo`: Status do usuário (Boolean)

#### MovimentacaoEstoque
- `id`: Identificador único (Long)
- `produto`: Produto relacionado (ManyToOne)
- `usuario`: Usuário responsável (ManyToOne)
- `tipo`: Tipo de movimentação - ENTRADA ou SAIDA (Enum)
- `quantidade`: Quantidade movimentada (Integer)
- `observacao`: Observações adicionais (TEXT)
- `dataHora`: Data e hora da movimentação (LocalDateTime, auto-gerado)

### 🎮 Controllers

#### LoginController (`/login`)
- Gerencia autenticação de usuários
- Integração com Spring Security

#### HomeController (`/home`, `/`)
- Dashboard principal
- Redirecionamento automático

#### ProdutoController (`/produto`)
- `GET /produto`: Listagem de todos os produtos
- `GET /produto/form-inserir`: Exibe formulário de cadastro
- `POST /produto/inserir`: Processa inserção de produto
- `GET /produto/form-alterar/{id}`: Exibe formulário de edição
- `POST /produto/alterar`: Processa atualização de produto
- `GET /produto/deletar/{id}`: Remove produto

#### EstoqueController (`/estoque`)
- `GET /estoque`: Exibe movimentações e formulário
- `POST /estoque/registrar-movimentacao`: Registra entrada/saída
- Validação de quantidade disponível
- Atualização automática do estoque do produto

### 🗄️ Repositories (Spring Data JPA)
- `ProdutoRepository`: Operações CRUD para produtos
- `UsuarioRepository`: Operações CRUD para usuários
- `MovimentacaoEstoqueRepository`: Operações CRUD para movimentações

### 🔒 Configuração de Segurança
- `SecurityConfig`: Configuração do Spring Security
- Autenticação baseada em formulário
- Autorização por perfil de usuário

## 🎨 Templates HTML com Thymeleaf

Todos os templates incluem:
- ✅ Navegação entre páginas usando `th:href="@{/rota}"`
- ✅ Formulários com integração `th:action` e `th:value`
- ✅ Design responsivo com CSS moderno
- ✅ Tema de cores inspirado em café (tons de marrom)

## 🔍 Endpoints Testáveis

1. **http://localhost:8080** → Redireciona para home
2. **http://localhost:8080/home** → Página inicial
3. **http://localhost:8080/login** → Página de login
4. **http://localhost:8080/produto** → Listagem de produtos
5. **http://localhost:8080/produto/form-inserir** → Formulário novo produto
6. **http://localhost:8080/produto/form-alterar** → Formulário editar produto
7. **http://localhost:8080/estoque** → Gerenciamento de estoque

## 🚧 Melhorias Futuras

Sugestões de funcionalidades para expansão do sistema:

1. **Dashboard com métricas**: Gráficos e estatísticas de vendas e estoque
2. **Módulo de vendas**: Registro de transações e emissão de cupons
3. **Relatórios**: Geração de relatórios em PDF/Excel
4. **Gestão de fornecedores**: Cadastro e controle de fornecedores
5. **Notificações**: Alertas de estoque baixo
6. **API REST**: Endpoints para integração com outros sistemas
7. **Backup automático**: Sistema de backup do banco de dados
8. **Histórico de alterações**: Auditoria completa de mudanças nos produtos

## 📞 Suporte

Para dúvidas ou problemas:
- Verifique se Java 17+ está instalado: `java -version`
- Verifique a porta 8080 disponível
- Consulte os logs na pasta `build/`

## 👨‍💻 Autor

Desenvolvido para o projeto acadêmico da disciplina de Desenvolvimento Web com Spring Boot.

## 📄 Licença

Este projeto foi desenvolvido para fins educacionais.

---

**Versão**: 0.0.1-SNAPSHOT
**Última Atualização**: Junho de 2026

# CafeAromaESabor
