# Sistema de Biblioteca

API REST desenvolvida em Java com Spring Boot para gerenciamento de usuarios, alunos, livros e emprestimos. O trabalho foi estruturado com separacao de responsabilidades e aplicacao dos principios SOLID, mantendo as regras de negocio nos services e o acesso aos dados por meio de contratos de repository.

## Objetivo

Disponibilizar uma base para as operacoes essenciais de uma biblioteca:

- cadastrar, listar, consultar e excluir usuarios;
- cadastrar, listar, consultar e excluir alunos;
- cadastrar, listar, consultar e excluir livros;
- registrar emprestimos;
- verificar a existencia do aluno e do livro antes de um emprestimo;
- impedir o emprestimo de um livro indisponivel;
- marcar livros como disponiveis ou emprestados;
- registrar a devolucao de um emprestimo.

## Tecnologias utilizadas

- Java 21;
- Spring Boot 4.1.1;
- Spring Web MVC, para a API REST;
- Spring Data JPA, incluido no projeto;
- MySQL Connector/J, configurado como dependencia de runtime;
- Lombok, para reduzir codigo repetitivo dos modelos;
- Maven Wrapper, para compilacao e execucao padronizadas;
- JUnit e Spring Boot Test, para o teste de carregamento do contexto.

## Arquitetura do projeto

A aplicacao segue uma organizacao em camadas:

```text
src/main/java/com/example/biblioteca/
├── controller/   # Entrada HTTP e definicao das rotas
├── service/      # Regras de negocio e orquestracao dos casos de uso
├── repository/   # Contratos e implementacoes de persistencia
└── model/        # Objetos que representam os dados do dominio
```

O fluxo principal de uma requisicao e:

```text
Cliente HTTP -> Controller -> Service -> Repository -> Dados
```

Essa separacao evita que os controllers conhecam detalhes de armazenamento e evita que os repositories concentrem regras de negocio.

## Funcionalidades implementadas

### Usuarios

Base URL: `/usuarios`

| Metodo | Rota | Funcao |
|---|---|---|
| GET | `/usuarios` | Lista todos os usuarios |
| GET | `/usuarios/{codUsuario}` | Busca um usuario pelo codigo |
| POST | `/usuarios` | Cadastra um usuario |
| DELETE | `/usuarios/{codUsuario}` | Exclui um usuario |

Campos do usuario: `codUsuario`, `nome`, `email` e `senha`.

### Alunos

Base URL: `/alunos`

| Metodo | Rota | Funcao |
|---|---|---|
| GET | `/alunos` | Lista todos os alunos |
| GET | `/alunos/{codAluno}` | Busca um aluno pelo codigo |
| POST | `/alunos` | Cadastra um aluno |
| DELETE | `/alunos/{codAluno}` | Exclui um aluno |

Campos do aluno: `codAluno`, `nome`, `matricula` e `curso`.

### Livros

Base URL: `/livros`

| Metodo | Rota | Funcao |
|---|---|---|
| GET | `/livros` | Lista todos os livros |
| GET | `/livros/{codLivro}` | Busca um livro pelo codigo |
| POST | `/livros` | Cadastra um livro |
| DELETE | `/livros/{codLivro}` | Exclui um livro |

Ao cadastrar um livro, o service define `disponivel` como `true`.

Campos do livro: `codLivro`, `titulo`, `autor`, `isbn` e `disponivel`.

### Emprestimos

Base URL: `/emprestimos`

| Metodo | Rota | Funcao |
|---|---|---|
| GET | `/emprestimos` | Lista todos os emprestimos |
| GET | `/emprestimos/{codEmprestimo}` | Busca um emprestimo pelo codigo |
| POST | `/emprestimos` | Registra um emprestimo |
| PUT | `/emprestimos/{codEmprestimo}/devolver` | Devolve um livro |

Ao registrar um emprestimo:

1. o aluno informado e validado;
2. o livro informado e validado;
3. a disponibilidade do livro e verificada;
4. o livro e marcado como indisponivel;
5. o emprestimo e marcado como ativo.

## Aplicacao dos principios SOLID

### S: Single Responsibility Principle

Cada classe possui uma responsabilidade principal:

- controllers cuidam da comunicacao HTTP e encaminham as requisicoes;
- services executam regras de negocio, como validar cadastros e controlar emprestimos;
- repositories definem operacoes de armazenamento;
- models representam os dados do dominio.

Por exemplo, `EmprestimoService` coordena o caso de uso do emprestimo, mas nao implementa a busca interna das colecoes de dados. Essa tarefa pertence ao repository.

### O: Open/Closed Principle

Os services trabalham com interfaces como `AlunoRepository`, `LivroRepository` e `EmprestimoRepository`. Assim, uma nova implementacao de armazenamento pode ser adicionada sem alterar as regras dos services.

Por exemplo, `LivroRepositoryImpl` pode ser substituido por uma implementacao baseada em banco de dados mantendo o contrato `LivroRepository` e a mesma camada de servico.

### L: Liskov Substitution Principle

As classes `AlunoRepositoryImpl`, `LivroRepositoryImpl`, `UsuarioRepositoryImpl` e `EmprestimoRepositoryImpl` implementam seus respectivos contratos e podem ser usadas no lugar das interfaces esperadas pelos services, respeitando as operacoes definidas: salvar, listar, buscar e excluir.

Esse contrato permite trocar a implementacao sem mudar o comportamento esperado pela camada que a consome.

### I: Interface Segregation Principle

As interfaces de repository sao especificas por agregado do dominio. Em vez de uma interface geral e grande para todos os dados, existem contratos menores:

- `AlunoRepository`;
- `LivroRepository`;
- `UsuarioRepository`;
- `EmprestimoRepository`.

Cada service conhece apenas a interface relacionada a sua responsabilidade, sem depender de metodos de entidades que nao utiliza.

### D: Dependency Inversion Principle

A camada de servico depende de abstracoes, e nao diretamente de uma estrutura concreta de armazenamento. Por exemplo, `LivroService` depende de `LivroRepository`, enquanto a implementacao concreta e fornecida pelo Spring por meio da anotacao `@Repository`.

A injecao de dependencias do Spring reduz o acoplamento entre as camadas e facilita testes e futuras substituicoes de infraestrutura.

## Regras de negocio centralizadas

- consultas inexistentes geram erro com mensagem especifica, como `Livro não encontrado.`;
- a exclusao confirma antes se o registro existe;
- livros novos iniciam disponiveis;
- um emprestimo so pode ser criado para aluno e livro existentes;
- um livro indisponivel nao pode ser emprestado;
- emprestimos novos iniciam ativos;
- a devolucao torna o emprestimo inativo e o livro disponivel.

## Persistencia atual

As implementacoes atuais dos repositories armazenam os dados em listas em memoria (`ArrayList`) e geram codigos sequenciais. Portanto, os dados sao perdidos quando a aplicacao e reiniciada.

O projeto tambem possui a dependencia do MySQL e configuracoes de datasource em `src/main/resources/application.properties`, mas os models ainda sao objetos simples e nao possuem anotacoes JPA como `@Entity`. Para utilizar o MySQL de forma efetiva, sera necessario implementar repositories persistentes e mapear as entidades JPA.

## Como executar

### Pre-requisitos

- JDK 21;
- Maven Wrapper, incluido no projeto;
- MySQL local, caso a configuracao de datasource seja mantida ativa.

### Compilar e testar

No Windows:

```powershell
.\mvnw.cmd clean test
```

Em sistemas Unix-like:

```bash
./mvnw clean test
```

### Iniciar a aplicacao

No Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Em sistemas Unix-like:

```bash
./mvnw spring-boot:run
```

A API fica disponivel, por padrao, em `http://localhost:8080`.

## Exemplos de requisicoes

Cadastrar um livro:

```http
POST /livros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "9780132350884"
}
```

Cadastrar um aluno:

```http
POST /alunos
Content-Type: application/json

{
  "nome": "Ana Souza",
  "matricula": "2026001",
  "curso": "Desenvolvimento de Software"
}
```

Registrar um emprestimo usando os codigos retornados pelos cadastros:

```http
POST /emprestimos
Content-Type: application/json

{
  "codIdAluno": 1,
  "codIdLivro": 1
}
```

Devolver um emprestimo:

```http
PUT /emprestimos/1/devolver
```

## Testes

O projeto possui um teste de integracao inicial, `BibliotecaApplicationTests`, que verifica o carregamento do contexto Spring com `@SpringBootTest`.

Como evolucao recomendada, podem ser adicionados testes unitarios dos services, testes dos controllers e cenarios especificos para emprestimo de livro indisponivel, busca de registro inexistente e devolucao.

## Possiveis evolucoes

- substituir o armazenamento em memoria por repositories JPA reais;
- mapear os models como entidades e relacionar aluno, livro e emprestimo;
- adicionar validacao de entrada com Bean Validation;
- criar tratamento global de excecoes e respostas HTTP adequadas;
- adicionar transacoes para garantir a consistencia do emprestimo e da devolucao;
- ampliar a cobertura de testes automatizados.
# BibliotecaSOLID
