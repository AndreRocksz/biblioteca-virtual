# Sistema de Gerenciamento de Biblioteca Digital

Aplicação Java executada em console para gerenciamento de um acervo bibliográfico, cadastro de usuários, controle de empréstimos e devoluções, com persistência automática dos dados e manutenção do histórico de movimentações.

Projeto desenvolvido como parte da formação em Desenvolvimento Back-End Java da EBAC — Escola Britânica de Artes Criativas e Tecnologia.

## Sumário

- [Sobre o projeto](#sobre-o-projeto)
- [Objetivos de aprendizagem](#objetivos-de-aprendizagem)
- [Tecnologias utilizadas](#tecnologias-utilizadas)
- [Funcionalidades](#funcionalidades)
- [Regras de negócio](#regras-de-negócio)
- [Arquitetura do projeto](#arquitetura-do-projeto)
- [Estrutura de arquivos](#estrutura-de-arquivos)
- [Decisões técnicas](#decisões-técnicas)
- [Tratamento de exceções](#tratamento-de-exceções)
- [Persistência de dados](#persistência-de-dados)
- [Acervo inicial](#acervo-inicial)
- [Como executar](#como-executar)
- [Exemplos de utilização](#exemplos-de-utilização)
- [Testes realizados](#testes-realizados)
- [Escopo e limitações](#escopo-e-limitações)
- [Autor](#autor)

## Sobre o projeto

O Sistema de Gerenciamento de Biblioteca Digital foi desenvolvido para solucionar o problema de organização de um acervo bibliográfico e controle das movimentações de livros entre usuários.

A aplicação permite cadastrar, consultar, pesquisar, ordenar e agrupar livros, além de identificar sua disponibilidade, registrar empréstimos e devoluções e consultar o histórico completo dessas operações.

Os dados são armazenados localmente em um arquivo binário por meio da serialização de objetos Java, permitindo recuperar o estado da biblioteca entre diferentes execuções da aplicação.

O projeto corresponde ao terceiro grande projeto prático da formação em Desenvolvimento Back-End Java da EBAC.

## Objetivos de aprendizagem

O desenvolvimento deste projeto teve como objetivo consolidar os seguintes conceitos:

- Programação Orientada a Objetos.
- Encapsulamento, abstração, herança e polimorfismo.
- Composição de objetos.
- Imutabilidade e cópias defensivas.
- Injeção de dependências por construtor.
- Separação de responsabilidades.
- Collections Framework.
- Generics.
- Implementação de `equals()` e `hashCode()`.
- Ordenação com `Comparable` e `Comparator`.
- Programação funcional.
- Stream API.
- Expressões lambda e referências a métodos.
- Manipulação de valores opcionais com `Optional` e `OptionalInt`.
- Expressões regulares.
- Normalização de textos.
- Tratamento de exceções.
- Criação de exceções personalizadas.
- Serialização e desserialização de objetos.
- Manipulação de arquivos com Java NIO.
- Manipulação de datas e horários com a API `java.time`.
- Validação de entradas e regras de negócio.
- Testes funcionais e de integração.

## Tecnologias utilizadas

| Tecnologia | Finalidade |
|---|---|
| Java 25 | Linguagem de programação |
| JDK 25 | Compilação e execução |
| IntelliJ IDEA | Ambiente de desenvolvimento |
| Java Collections Framework | Manipulação das coleções |
| Stream API | Consultas, filtros, ordenações e agrupamentos |
| Java IO | Serialização e desserialização |
| Java NIO | Manipulação de arquivos e diretórios |
| Java Time | Registro e formatação de datas e horários |
| Regex | Validação e tratamento de textos |
| Git | Controle de versão |
| GitHub | Hospedagem do código-fonte |

A aplicação utiliza exclusivamente recursos da biblioteca padrão do Java, dispensando dependências externas, frameworks e gerenciadores de pacotes.

## Funcionalidades

### Gestão de livros

- Cadastro de livros com título, autor e ano de publicação.
- Prevenção de cadastros duplicados.
- Listagem completa do acervo.
- Identificação da disponibilidade de cada livro.
- Pesquisa parcial por título.
- Pesquisa parcial por autor.
- Pesquisa independente de letras maiúsculas, minúsculas e acentuação.
- Ordenação alfabética por título.
- Ordenação por ano de publicação.
- Agrupamento de livros por autor.
- Listagem exclusiva de livros disponíveis.

### Gestão de usuários

- Cadastro de usuários com nome e e-mail.
- Validação de nomes e endereços de e-mail.
- Prevenção de e-mails duplicados.
- Listagem de usuários cadastrados.
- Pesquisa de usuários por e-mail.

### Gestão de empréstimos

- Registro de empréstimos vinculando livros e usuários.
- Pesquisa e seleção de livros por título.
- Identificação de livros homônimos.
- Verificação da existência do usuário.
- Verificação da disponibilidade do livro.
- Registro automático da data e hora do empréstimo.
- Registro de devoluções.
- Registro automático da data e hora da devolução.
- Listagem de empréstimos ativos.
- Consulta ao histórico completo de empréstimos.

### Persistência e utilização

- Criação automática do arquivo de dados.
- Inicialização automática do acervo.
- Salvamento após operações que alteram os dados.
- Recuperação das informações entre execuções.
- Tratamento de falhas de leitura e gravação.
- Menus temáticos.
- Cancelamento de operações.
- Validação de entradas inválidas.
- Mensagens de sucesso, informação e erro.

### Desafios extras implementados

Os três desafios opcionais propostos na atividade foram implementados.

| Desafio | Situação |
|---|---|
| Listar somente os livros disponíveis | Implementado |
| Listar somente os livros emprestados | Implementado |
| Registrar o histórico de empréstimos com usuários, datas e horários | Implementado |

## Regras de negócio

### Livros

- O título e o autor são obrigatórios.
- Campos contendo somente espaços são rejeitados.
- O ano de publicação deve estar entre 1 e o ano corrente.
- Um livro é identificado pela combinação de título, autor e ano de publicação.
- Livros com a mesma combinação de atributos de identificação não podem ser cadastrados novamente.
- Livros com títulos iguais podem coexistir quando o autor ou o ano de publicação forem diferentes.
- Cada registro representa um livro que pode possuir somente um empréstimo ativo por vez.

### Usuários

- O nome e o e-mail são obrigatórios.
- O nome deve possuir entre 2 e 100 caracteres.
- São permitidas letras, caracteres acentuados, espaços, hífens e apóstrofos, respeitando a estrutura validada.
- O e-mail deve possuir formato válido segundo as regras adotadas pela aplicação.
- O e-mail deve possuir no máximo 254 caracteres.
- A parte anterior ao caractere `@` deve possuir no máximo 64 caracteres.
- Espaços internos em endereços de e-mail são rejeitados.
- O e-mail é utilizado como identificador único do usuário.
- Usuários com nomes iguais e e-mails diferentes podem coexistir.
- Diferenças entre letras maiúsculas e minúsculas não permitem o cadastro duplicado de um e-mail.

### Empréstimos e devoluções

- Somente usuários cadastrados podem realizar empréstimos.
- Somente livros cadastrados podem ser emprestados.
- Um livro com empréstimo ativo permanece indisponível.
- Um usuário pode possuir vários empréstimos ativos simultaneamente.
- A devolução exige a existência de um empréstimo ativo para o livro selecionado.
- A devolução encerra o empréstimo e libera o livro para uma nova movimentação.
- Um empréstimo encerrado permanece registrado no histórico.
- Uma devolução não pode possuir data anterior à data do empréstimo.
- Operações rejeitadas pelas regras de negócio preservam os dados existentes.

## Arquitetura do projeto

A aplicação foi organizada em pacotes com responsabilidades específicas, buscando coesão, encapsulamento e baixo acoplamento.

| Pacote | Responsabilidade |
|---|---|
| `apresentacao` | Interação com o usuário, navegação e leitura de entradas |
| `modelo` | Representação das entidades do domínio |
| `servico` | Regras de negócio e coordenação das operações |
| `persistencia` | Armazenamento e recuperação dos dados |
| `excecao` | Exceções personalizadas de negócio |
| `util` | Validação e normalização de informações |
| `inicializacao` | Construção do acervo inicial |

A classe `Main` é responsável pela inicialização da aplicação e pela conexão entre os componentes.

### Diagrama da arquitetura

```mermaid
flowchart TD
    A[Main] --> B[EntradaConsole]
    A --> C[PersistenciaBiblioteca]
    A --> D[AcervoInicial]
    A --> E[Biblioteca]
    A --> F[MenuPrincipal]

    F --> G[MenuLivro]
    F --> H[MenuUsuario]
    F --> I[MenuEmprestimo]

    G --> B
    H --> B
    I --> B

    G --> E
    H --> E
    I --> E

    E --> J[DadosBiblioteca]
    E --> C

    J --> K[Livro]
    J --> L[Usuario]
    J --> M[Emprestimo]

    M --> K
    M --> L

    C --> N[(biblioteca.dat)]
    D --> K
```

### Entidades do domínio

| Entidade | Responsabilidade |
|---|---|
| `Livro` | Representar as informações bibliográficas e a identidade de um livro |
| `Usuario` | Representar os dados cadastrais e a identidade de um usuário |
| `Emprestimo` | Representar a associação entre livro, usuário e período do empréstimo |

### Relacionamento entre as entidades

```mermaid
classDiagram
    class Livro {
        -String titulo
        -String autor
        -int anoPublicacao
        +compareTo(Livro) int
        +equals(Object) boolean
        +hashCode() int
    }

    class Usuario {
        -String nome
        -String email
        +equals(Object) boolean
        +hashCode() int
    }

    class Emprestimo {
        -Livro livro
        -Usuario usuario
        -LocalDateTime dataHoraEmprestimo
        -LocalDateTime dataHoraDevolucao
        +estaAtivo() boolean
        +registrarDevolucao() void
        +copiar() Emprestimo
    }

    class DadosBiblioteca {
        -ArrayList~Livro~ livros
        -ArrayList~Usuario~ usuarios
        -ArrayList~Emprestimo~ emprestimos
    }

    DadosBiblioteca "1" o-- "0..*" Livro
    DadosBiblioteca "1" o-- "0..*" Usuario
    DadosBiblioteca "1" o-- "0..*" Emprestimo
    Emprestimo "0..*" --> "1" Livro
    Emprestimo "0..*" --> "1" Usuario
```

## Estrutura de arquivos

O projeto possui 22 classes Java distribuídas entre o pacote base e sete subpacotes.

```text
biblioteca-virtual/
├── .gitignore
├── README.md
└── src/
    └── br/
        └── com/
            └── ebac/
                └── biblioteca/
                    ├── Main.java
                    │
                    ├── apresentacao/
                    │   ├── EntradaConsole.java
                    │   ├── MenuEmprestimo.java
                    │   ├── MenuLivro.java
                    │   ├── MenuPrincipal.java
                    │   └── MenuUsuario.java
                    │
                    ├── excecao/
                    │   ├── BibliotecaException.java
                    │   ├── LivroDuplicadoException.java
                    │   ├── LivroIndisponivelException.java
                    │   ├── LivroNaoEmprestadoException.java
                    │   ├── LivroNaoEncontradoException.java
                    │   ├── UsuarioDuplicadoException.java
                    │   └── UsuarioNaoEncontradoException.java
                    │
                    ├── inicializacao/
                    │   └── AcervoInicial.java
                    │
                    ├── modelo/
                    │   ├── Emprestimo.java
                    │   ├── Livro.java
                    │   └── Usuario.java
                    │
                    ├── persistencia/
                    │   ├── DadosBiblioteca.java
                    │   └── PersistenciaBiblioteca.java
                    │
                    ├── servico/
                    │   └── Biblioteca.java
                    │
                    └── util/
                        ├── NormalizadorTexto.java
                        └── Validador.java
```

Durante a execução, a aplicação gera automaticamente o diretório de armazenamento local.

```text
dados/
└── biblioteca.dat
```

Esse diretório permanece fora do controle de versão.

## Decisões técnicas

As decisões de projeto foram orientadas pelos requisitos da atividade, pelos conceitos estudados durante a formação e pela necessidade de manter uma solução organizada, consistente e adequada ao escopo acadêmico.

### 1. Consolidação dos requisitos

O desenvolvimento considerou as funcionalidades presentes no enunciado escrito e nas orientações apresentadas durante as videoaulas.

As diferenças entre os materiais foram resolvidas preservando as funcionalidades complementares.

| Orientação ou divergência | Decisão adotada |
|---|---|
| Pesquisa por título ou por autor | Implementação das duas modalidades |
| Ordenação por título ou por ano | Implementação dos dois critérios |
| Pesquisa de usuários por e-mail | Disponibilização no menu de usuários |
| Agrupamento de livros por autor | Implementação com `Collectors.groupingBy()` |
| Listagem de livros emprestados apresentada como opcional | Implementação completa |
| Histórico de empréstimos apresentado como opcional | Implementação completa |
| Listagem exclusiva de livros disponíveis | Implementação completa |
| Exceções personalizadas ou mensagens simples | Exceções de negócio com tratamento na apresentação |
| Arquivos de texto e serialização em `.dat` | Serialização binária de objetos em arquivo `.dat` |
| Menu único apresentado no fluxograma | Organização das operações em submenus temáticos |
| Atributo booleano de disponibilidade sugerido em `Livro` | Disponibilidade determinada pelos empréstimos ativos |
| Métodos de persistência sugeridos em `Biblioteca` | Separação da persistência em uma classe própria |
| Implementação opcional de `Comparable` | Ordenação natural implementada em `Livro` |

### 2. Definição do escopo

Foram implementados todos os requisitos funcionais e os três desafios extras da atividade.

O escopo foi mantido concentrado nos conceitos estudados durante a formação.

Funcionalidades como multas, prazos de devolução, reservas, autenticação e controle de múltiplos exemplares idênticos ficaram fora desta versão.

Essa delimitação permitiu aprofundar a implementação das regras de negócio, da persistência e do tratamento de erros sem ampliar desnecessariamente a complexidade do sistema.

### 3. Identificação dos livros por chave natural composta

A identidade de um livro é determinada pela combinação dos seguintes atributos:

- Título.
- Autor.
- Ano de publicação.

Essa estratégia permite diferenciar livros homônimos e publicações de anos distintos utilizando informações já disponíveis no cadastro.

A aplicação dispensa identificadores numéricos permanentes, UUIDs e ISBNs.

Quando uma pesquisa encontra vários resultados, o sistema apresenta uma numeração temporária para seleção.

```text
1. Duna — Frank Herbert (1965)
2. Duna — Frank Herbert (1980)

Número do livro: 2
```

A numeração existe somente durante a operação de consulta. A identificação permanente continua baseada na chave natural composta.

### 4. Identificação dos usuários por e-mail

O e-mail foi adotado como identificador único dos usuários.

Antes das comparações, o endereço é normalizado com remoção dos espaços externos e conversão para letras minúsculas.

Dessa forma, os seguintes valores representam o mesmo identificador:

```text
usuario@example.com
USUARIO@EXAMPLE.COM
Usuario@Example.com
```

A utilização do e-mail como chave permite que usuários com nomes iguais sejam cadastrados e identificados corretamente.

### 5. Igualdade lógica e contrato de hashCode

As classes `Livro` e `Usuario` implementam `equals()` e `hashCode()` de acordo com suas respectivas regras de identidade.

| Classe | Critério de igualdade |
|---|---|
| `Livro` | Título normalizado, autor normalizado e ano |
| `Usuario` | E-mail normalizado |

A implementação permite identificar objetos logicamente equivalentes, inclusive após operações de desserialização.

Os mesmos atributos utilizados na igualdade são considerados no cálculo do código hash.

A classe `Emprestimo` preserva a identidade individual de cada movimentação, permitindo que o mesmo usuário realize empréstimos sucessivos do mesmo livro sem perder registros anteriores.

### 6. Imutabilidade e encapsulamento

As entidades `Livro` e `Usuario` foram implementadas com atributos privados e finais, inicializados por construtores e acessíveis por métodos de consulta.

A ausência de setters públicos protege os atributos utilizados na identificação dos registros.

As classes concretas foram declaradas como `final` para preservar seus contratos e evitar extensões desnecessárias.

A classe `Emprestimo` oferece uma operação específica para registrar a devolução, mantendo o controle das alterações permitidas em seu estado.

### 7. Modelagem dos empréstimos

Foi criada uma entidade própria para representar o relacionamento entre livros e usuários.

Cada empréstimo armazena:

- Referência ao livro.
- Referência ao usuário.
- Data e hora do empréstimo.
- Data e hora da devolução.

A existência dessa entidade permite implementar o controle de disponibilidade, a identificação dos usuários responsáveis e o histórico de movimentações em uma única estrutura.

### 8. Disponibilidade calculada pelos empréstimos ativos

A disponibilidade dos livros é determinada pela existência de empréstimos ativos.

| Condição | Situação |
|---|---|
| Existe empréstimo ativo para o livro | Emprestado |
| Não existe empréstimo ativo para o livro | Disponível |

Um empréstimo é considerado ativo enquanto sua data de devolução permanece ausente.

Essa decisão elimina a necessidade de manter simultaneamente um atributo booleano de disponibilidade em `Livro` e um registro de empréstimo separado.

A existência de uma única fonte para essa informação reduz o risco de inconsistências.

### 9. Histórico e registro temporal

As datas e os horários são armazenados utilizando `LocalDateTime`.

O momento do empréstimo é registrado automaticamente durante a criação da movimentação.

O momento da devolução é registrado quando a operação é concluída.

O histórico apresenta os registros em ordem cronológica decrescente, permitindo consultar primeiro os empréstimos mais recentes.

A apresentação utiliza `DateTimeFormatter` com o padrão:

```text
dd/MM/yyyy HH:mm
```

Os registros encerrados permanecem armazenados, permitindo acompanhar as diferentes movimentações de um mesmo livro ao longo do tempo.

### 10. Validação e normalização de dados

As responsabilidades de validação e normalização foram distribuídas entre duas classes utilitárias.

| Classe | Responsabilidade |
|---|---|
| `Validador` | Verificar a validade dos dados informados |
| `NormalizadorTexto` | Padronizar textos para armazenamento, comparação e pesquisa |

As validações incluem:

- Rejeição de valores nulos.
- Rejeição de campos obrigatórios vazios.
- Remoção de espaços externos.
- Redução de espaços consecutivos.
- Validação dos limites de tamanho.
- Validação de nomes por expressões regulares.
- Validação de e-mails por expressões regulares.
- Verificação dinâmica do limite máximo do ano de publicação.

Os componentes de apresentação permitem corrigir entradas inválidas durante o preenchimento dos formulários.

As entidades também validam seus próprios dados durante a construção, preservando as regras mesmo quando utilizadas diretamente pela camada de serviço.

### 11. Diferenciação entre comparação e pesquisa

Foram adotadas estratégias distintas para identificação de registros e pesquisa textual.

| Operação | Tratamento aplicado |
|---|---|
| Identidade de livros | Normalização de espaços, caixa e representação Unicode NFC |
| Pesquisa de livros | Normalização de espaços, caixa e remoção de marcas diacríticas |
| Identidade de usuários | Normalização de caixa e remoção de espaços externos |
| Agrupamento por autor | Normalização de caixa, espaços e representação Unicode |

A utilização de `Normalizer`, `Locale.ROOT` e expressões regulares permite realizar consultas mais flexíveis.

Uma pesquisa por `furia`, por exemplo, localiza o livro `A Fúria dos Reis`.

A identificação dos registros preserva a distinção entre caracteres acentuados e não acentuados.

### 12. Collections e Generics

As coleções foram escolhidas conforme o comportamento esperado de cada operação.

| Estrutura | Aplicação |
|---|---|
| `List<Livro>` | Armazenamento e consulta do acervo |
| `List<Usuario>` | Armazenamento e consulta dos usuários |
| `List<Emprestimo>` | Armazenamento das movimentações |
| `ArrayList` | Implementação das listas internas e construção de estados atualizados |
| `HashSet<Livro>` | Verificação de disponibilidade e identificação de duplicidades no acervo inicial |
| `Map<String, List<Livro>>` | Agrupamento de livros por autor |
| `LinkedHashMap` | Preservação da ordem de inserção dos grupos |

As referências são declaradas utilizando interfaces de coleções sempre que apropriado.

A utilização de Generics proporciona segurança de tipos durante a compilação.

O uso de conjuntos temporários permite reduzir o custo médio da consulta de disponibilidade durante a listagem de vários livros.

### 13. Proteção das coleções e cópias defensivas

Os métodos de consulta utilizam recursos como `List.copyOf()`, `Stream.toList()` e `Collections.unmodifiableMap()` para evitar alterações estruturais externas nas coleções retornadas.

As entidades imutáveis podem ser compartilhadas com segurança entre diferentes listas.

Os empréstimos, por possuírem estado modificável, recebem tratamento adicional através de um construtor de cópia e do método `copiar()`.

Durante uma devolução, o empréstimo original permanece preservado enquanto sua cópia é atualizada e submetida à persistência.

Essa estratégia evita que uma falha de gravação altere antecipadamente a situação do empréstimo mantido em memória.

### 14. Ordenação com Comparable e Comparator

A classe `Livro` implementa `Comparable<Livro>` para estabelecer sua ordenação natural.

Os critérios são aplicados na seguinte sequência:

1. Título.
2. Autor.
3. Ano de publicação.

Os critérios adicionais permitem desempatar livros com títulos iguais e manter a coerência com a implementação de `equals()`.

A ordenação por ano utiliza `Comparator.comparingInt()` e a ordenação natural como critério de desempate.

O histórico de empréstimos utiliza `Comparator.comparing()` associado a `reversed()` para apresentar as movimentações mais recentes primeiro.

A classe `Usuario` preserva a ordem de cadastro, dispensando uma ordenação natural específica.

### 15. Programação funcional

A Stream API foi utilizada nas operações de consulta e transformação de coleções.

| Recurso | Aplicação |
|---|---|
| `stream()` | Criação de fluxos de processamento |
| `filter()` | Filtragem de livros, usuários e empréstimos |
| `map()` | Transformação de elementos e criação de cópias |
| `sorted()` | Ordenação das consultas |
| `findFirst()` | Localização de registros |
| `noneMatch()` | Verificação de disponibilidade |
| `collect()` | Acumulação dos resultados |
| `Collectors.groupingBy()` | Agrupamento dos livros por autor |
| `Collectors.toUnmodifiableList()` | Construção de listas protegidas |
| `toList()` | Materialização dos resultados |

Expressões lambda e referências a métodos são utilizadas para representar critérios de filtragem, transformação e comparação.

Laços tradicionais foram mantidos em operações nas quais o controle explícito de índices facilita a implementação, como a substituição de um empréstimo durante uma devolução.

### 16. Utilização de Optional

A aplicação utiliza `Optional` e `OptionalInt` para representar resultados que podem estar ausentes.

| Tipo | Aplicação |
|---|---|
| `Optional<Usuario>` | Resultado da pesquisa de usuário |
| `Optional<Livro>` | Seleção de um livro durante uma operação |
| `Optional<DadosBiblioteca>` | Resultado do carregamento inicial |
| `Optional<String>` | Entrada textual que pode ser cancelada |
| `OptionalInt` | Entrada numérica que pode ser cancelada |

Essa estratégia permite diferenciar campos cancelados, registros inexistentes e valores válidos sem depender de números especiais ou referências nulas como sinalizadores de cancelamento.

### 17. Centralização das regras de negócio

A classe `Biblioteca` concentra as operações de cadastro, consulta, ordenação, empréstimo e devolução.

A manutenção de uma única classe de serviço foi escolhida considerando a dimensão e a coesão do domínio da aplicação.

A interface de console permanece responsável pela interação com o usuário, enquanto as operações de armazenamento são executadas por `PersistenciaBiblioteca`.

Essa organização mantém as regras reutilizáveis e permite testar a lógica do sistema independentemente dos menus.

### 18. Organização dos pacotes

O projeto utiliza o pacote base `br.com.ebac.biblioteca`, seguindo a convenção de nomenclatura hierárquica de pacotes Java e o contexto acadêmico da formação.

Os subpacotes agrupam classes por responsabilidade.

A classe `Main` permanece diretamente no pacote base, atuando como ponto de entrada da aplicação.

### 19. Composição e injeção de dependências

Os principais componentes recebem suas dependências através dos construtores.

A mesma instância de `Biblioteca` é compartilhada entre os menus.

A mesma instância de `EntradaConsole` é utilizada durante toda a execução.

Essa decisão permite compartilhar o estado da aplicação, controlar o ciclo de vida dos recursos e simular entradas durante os testes.

### 20. Organização da interface de console

O menu principal foi dividido em três áreas temáticas.

```text
Biblioteca Digital
├── Gestão de livros
├── Gestão de usuários
└── Empréstimos e devoluções
```

Essa organização acomoda as funcionalidades obrigatórias e opcionais em menus menores e mantém agrupadas as operações relacionadas.

Foram adotados os seguintes comportamentos de navegação:

- Opção `0` para retornar ao menu anterior.
- Opção `0` no menu principal para encerrar a aplicação.
- Comando `/cancelar` durante o preenchimento de campos.
- Repetição da leitura de entradas inválidas.
- Pausa por ENTER após operações dos submenus.
- Numeração temporária dos resultados de pesquisa.
- Mensagens padronizadas de sucesso, informação e erro.

### 21. Centralização da leitura de entradas

A classe `EntradaConsole` utiliza uma única instância de `Scanner`, criada pela `Main`.

Todas as entradas são lidas com `nextLine()`.

Valores inteiros são convertidos explicitamente com `Integer.parseInt()`.

Essa abordagem evita problemas relacionados ao consumo de quebras de linha ao alternar métodos de leitura numérica e textual.

O encerramento do recurso ocorre no bloco `finally` do fluxo principal.

### 22. Estratégia de persistência

A aplicação utiliza um único arquivo binário para armazenar o estado da biblioteca.

A classe `DadosBiblioteca` agrega as coleções de livros, usuários e empréstimos.

A serialização conjunta preserva os relacionamentos entre os objetos e permite recuperar um estado correspondente às três coleções.

A estratégia também simplifica a coordenação das operações de leitura e gravação.

### 23. Salvamento automático e consistência dos dados

Cada operação que altera o estado da biblioteca prepara uma nova representação dos dados.

A persistência dessa representação ocorre antes da substituição do estado atual mantido em memória.

O fluxo de atualização segue as seguintes etapas:

1. Validar os dados e as regras de negócio.
2. Preparar as coleções atualizadas.
3. Construir uma nova instância de `DadosBiblioteca`.
4. Gravar e validar um arquivo temporário.
5. Substituir o arquivo de persistência.
6. Atualizar o estado utilizado pela aplicação.

Esse procedimento reduz o risco de inconsistências após falhas de gravação.

### 24. Inicialização automática do acervo

O projeto disponibiliza um acervo inicial composto por 20 livros.

Sua criação ocorre exclusivamente quando o arquivo de persistência está ausente.

Caso o arquivo já exista, o sistema recupera os dados armazenados.

Um acervo vazio anteriormente persistido permanece vazio, evitando o repovoamento indevido da biblioteca.

Falhas de leitura são comunicadas ao usuário e interrompem a inicialização sem recriar automaticamente o arquivo existente.

### 25. Estratégia de testes

O projeto foi desenvolvido em etapas incrementais, com compilação e validação das funcionalidades após sua implementação.

Foram utilizados testes temporários escritos em Java, simulações de entrada e saída do console e execuções independentes da aplicação.

A estratégia adotada dispensou a utilização de JUnit e frameworks externos para manter o ambiente de desenvolvimento alinhado ao conteúdo estudado durante a formação.

## Tratamento de exceções

A aplicação possui uma hierarquia própria de exceções de negócio.

```text
Exception
└── BibliotecaException
    ├── LivroDuplicadoException
    ├── LivroIndisponivelException
    ├── LivroNaoEmprestadoException
    ├── LivroNaoEncontradoException
    ├── UsuarioDuplicadoException
    └── UsuarioNaoEncontradoException
```

A classe abstrata `BibliotecaException` estende `Exception`.

As exceções específicas foram implementadas como checked exceptions, tornando explícita a necessidade de tratamento ou propagação das falhas de negócio.

| Exceção | Situação |
|---|---|
| `LivroDuplicadoException` | Tentativa de cadastrar um livro já existente |
| `LivroIndisponivelException` | Tentativa de emprestar um livro indisponível |
| `LivroNaoEmprestadoException` | Tentativa de devolver um livro sem empréstimo ativo |
| `LivroNaoEncontradoException` | Operação com um livro ausente do acervo |
| `UsuarioDuplicadoException` | Tentativa de cadastrar um e-mail já existente |
| `UsuarioNaoEncontradoException` | Tentativa de realizar um empréstimo para um usuário inexistente |

Também são utilizadas exceções da biblioteca padrão do Java.

| Exceção | Finalidade |
|---|---|
| `IllegalArgumentException` | Validação de argumentos e dados inválidos |
| `IllegalStateException` | Proteção contra estados inconsistentes |
| `NumberFormatException` | Tratamento de conversões numéricas inválidas |
| `IOException` | Tratamento de falhas de entrada e saída |
| `ClassNotFoundException` | Tratamento de classes indisponíveis durante a desserialização |
| `InvalidObjectException` | Identificação de um objeto raiz incompatível com os dados esperados |
| `NoSuchElementException` | Tratamento do encerramento inesperado da entrada do console |

Falhas recuperáveis são apresentadas ao usuário através de mensagens específicas, permitindo continuar a utilização do sistema.

Consultas sem resultados são tratadas como situações normais de utilização e recebem mensagens informativas.

O fluxo normal do console preserva a apresentação de mensagens compreensíveis, sem exposição de stack traces ao usuário.

## Persistência de dados

A aplicação utiliza o seguinte arquivo relativo ao diretório de execução:

```text
dados/biblioteca.dat
```

As classes `Livro`, `Usuario`, `Emprestimo` e `DadosBiblioteca` implementam `Serializable` e definem explicitamente o atributo `serialVersionUID`.

### Recursos utilizados

- `ObjectOutputStream` para serialização.
- `ObjectInputStream` para desserialização.
- `ObjectInputFilter` para restrições de desserialização.
- `Path` e `Files` para manipulação de arquivos.
- `try-with-resources` para fechamento automático dos fluxos.
- `try-catch-finally` para tratamento de falhas e gerenciamento do fluxo principal.

### Fluxo de inicialização

```mermaid
flowchart TD
    A[Iniciar aplicação] --> B{Arquivo de dados existe?}

    B -- Não --> C[Criar acervo inicial]
    C --> D[Salvar dados iniciais]
    D --> E[Inicializar biblioteca]

    B -- Sim --> F[Carregar dados]
    F --> G{Leitura concluída?}

    G -- Sim --> E
    G -- Não --> H[Informar erro e preservar arquivo]

    E --> I[Exibir menu principal]
    H --> J[Encerrar inicialização]
```

### Proteção durante a gravação

O processo de salvamento utiliza um arquivo temporário criado no mesmo diretório do arquivo definitivo.

Após a serialização, o arquivo temporário é lido novamente para verificar se pode ser desserializado.

A substituição do arquivo definitivo utiliza movimentação atômica quando suportada pelo sistema de arquivos. Em ambientes incompatíveis, é utilizada a substituição convencional.

Quando ocorre uma falha antes da conclusão do processo, a aplicação tenta remover o arquivo temporário e preserva o estado anterior mantido em memória.

### Restrições de desserialização

A aplicação utiliza um filtro de desserialização que restringe as classes aceitas e estabelece limites para o processamento do arquivo.

| Parâmetro | Limite configurado |
|---|---:|
| Profundidade do grafo de objetos | 20 |
| Referências | 100.000 |
| Comprimento de arrays | 100.000 |
| Bytes processados pelo filtro | 52.428.800 |

Essas restrições complementam a verificação do tipo do objeto recuperado.

O arquivo de persistência deve permanecer sob controle local da aplicação. A utilização de arquivos serializados provenientes de fontes desconhecidas deve ser evitada.

## Acervo inicial

O acervo inicial foi selecionado para disponibilizar dados reais de obras literárias e permitir testar pesquisas, ordenações, agrupamentos e movimentações desde a primeira execução.

A seleção reúne fantasia, horror cósmico, terror e ficção científica.

| Nº | Título | Autor | Ano |
|---:|---|---|---:|
| 1 | A Guerra dos Tronos | George R. R. Martin | 1996 |
| 2 | A Fúria dos Reis | George R. R. Martin | 1998 |
| 3 | A Tormenta de Espadas | George R. R. Martin | 2000 |
| 4 | O Festim dos Corvos | George R. R. Martin | 2005 |
| 5 | A Dança dos Dragões | George R. R. Martin | 2011 |
| 6 | O Cavaleiro dos Sete Reinos | George R. R. Martin | 2015 |
| 7 | Fogo & Sangue | George R. R. Martin | 2018 |
| 8 | A Cor que Caiu do Espaço | H. P. Lovecraft | 1927 |
| 9 | O Chamado de Cthulhu | H. P. Lovecraft | 1928 |
| 10 | O Horror de Dunwich | H. P. Lovecraft | 1929 |
| 11 | Um Sussurro nas Trevas | H. P. Lovecraft | 1931 |
| 12 | Nas Montanhas da Loucura | H. P. Lovecraft | 1936 |
| 13 | A Sombra sobre Innsmouth | H. P. Lovecraft | 1936 |
| 14 | O Pescador | John Langan | 2016 |
| 15 | A Balada do Black Tom | Victor LaValle | 2016 |
| 16 | Território Lovecraft | Matt Ruff | 2016 |
| 17 | Duna | Frank Herbert | 1965 |
| 18 | O Iluminado | Stephen King | 1977 |
| 19 | It: A Coisa | Stephen King | 1986 |
| 20 | Jurassic Park | Michael Crichton | 1990 |

Os anos apresentados correspondem aos valores cadastrados na implementação do acervo inicial.

A classe `AcervoInicial` também verifica a existência de registros duplicados antes de disponibilizar a coleção.

## Como executar

### Pré-requisitos

- JDK 25.
- Git, caso o projeto seja obtido através de clonagem.
- Terminal compatível com UTF-8.
- IntelliJ IDEA ou outra IDE Java, opcionalmente.

### Clonagem do repositório

```bash
git clone https://github.com/AndreRocksz/biblioteca-virtual.git
cd biblioteca-virtual
```

### Verificação do ambiente

```bash
java -version
javac -version
```

### Execução pelo IntelliJ IDEA

1. Abra o IntelliJ IDEA.
2. Selecione a opção `Open`.
3. Abra a pasta raiz `biblioteca-virtual`.
4. Configure o SDK do projeto para o JDK 25.
5. Verifique se a pasta `src` está reconhecida como `Sources Root`.
6. Abra a classe `Main.java`.
7. Execute o método `main()`.

Mantenha a raiz do projeto como diretório de trabalho para que o arquivo de persistência seja criado na localização esperada.

### Execução pelo terminal

A partir da raiz do projeto, execute:

```bash
javac -encoding UTF-8 -sourcepath src -d out src/br/com/ebac/biblioteca/Main.java
java -Dstdout.encoding=UTF-8 -cp out br.com.ebac.biblioteca.Main
```

O compilador localizará as classes referenciadas através do diretório de código-fonte.

Na primeira execução, o sistema criará automaticamente:

```text
dados/biblioteca.dat
```

As próximas execuções recuperarão os dados persistidos.

## Exemplos de utilização

### Menu principal

```text
========================================
         BIBLIOTECA DIGITAL
========================================
1 - Gestão de livros
2 - Gestão de usuários
3 - Empréstimos e devoluções
0 - Sair
========================================
Escolha uma opção:
```

### Cadastro de usuário

```text
========== CADASTRO DE USUÁRIO ==========

[INFO] Digite /cancelar para interromper o cadastro.

Nome: Ana Lima
E-mail: ana@example.com

[SUCESSO] Usuário cadastrado com sucesso.
```

### Pesquisa de livros

```text
========== BUSCA POR TÍTULO ==========

Informe o título ou /cancelar: furia

========== LIVROS ==========

1. A Fúria dos Reis
   Autor: George R. R. Martin
   Ano: 1998
   Situação: Disponível

Total de livros: 1
```

### Realização de empréstimo

```text
[INFO] Digite /cancelar em qualquer campo para voltar.

Título ou parte do título: Duna

1. Duna — Frank Herbert (1965)

Número do livro: 1
E-mail do usuário: ana@example.com

[SUCESSO] Empréstimo registrado com sucesso.
```

### Histórico de empréstimos

```text
========== HISTÓRICO ==========

Livro: Duna — Frank Herbert (1965)
Usuário: Ana Lima (ana@example.com)
Empréstimo: 18/12/2026 14:35
Devolução: Pendente

Livro: Fogo & Sangue — George R. R. Martin (2018)
Usuário: Carlos Lima (carlos@example.com)
Empréstimo: 17/12/2026 10:20
Devolução: 18/12/2026 09:15

Total de empréstimos: 2
```

### Cancelamento de operação

```text
Título: Solaris
Autor: /cancelar

[INFO] Operação cancelada.
```

### Tratamento de entrada inválida

```text
Ano de publicação: abc
[ERRO] Digite um número inteiro válido.

Ano de publicação: 1961
```

Os exemplos utilizam dados fictícios para demonstrar o comportamento do sistema.

## Testes realizados

O desenvolvimento foi acompanhado por verificações incrementais de compilação, validação de regras de negócio, persistência e integração dos componentes.

A bateria final foi executada com o JDK 25.0.5.1 LTS, utilizando testes temporários em Java e dados isolados do armazenamento da aplicação.

### Resultado da bateria final

| Componente | Verificações aprovadas | Falhas |
|---|---:|---:|
| Entrada de console | 50 | 0 |
| Menu de livros | 89 | 0 |
| Menu de usuários | 55 | 0 |
| Menu de empréstimos | 56 | 0 |
| Menu principal | 12 | 0 |
| Inicialização da aplicação | 13 | 0 |
| Integração entre execuções independentes | 22 | 0 |
| **Total** | **297** | **0** |

A compilação das 22 classes foi realizada com a verificação de avisos habilitada.

### Cenários verificados durante o desenvolvimento

- Cadastro de livros e usuários.
- Validação de campos obrigatórios.
- Validação de nomes e e-mails.
- Tratamento de entradas numéricas inválidas.
- Verificação de duplicidades.
- Igualdade lógica entre objetos.
- Pesquisa parcial e normalização de textos.
- Ordenação por título e ano.
- Agrupamento por autor.
- Seleção de livros homônimos.
- Empréstimos simultâneos de livros diferentes.
- Tentativas de empréstimos duplicados.
- Devoluções válidas e inválidas.
- Preservação do histórico.
- Proteção das coleções retornadas.
- Cancelamento de operações.
- Navegação entre menus.
- Inicialização automática do acervo.
- Recuperação de dados persistidos.
- Tratamento de arquivos corrompidos.
- Simulação de falhas de gravação.
- Preservação do estado após operações malsucedidas.
- Encerramento e reinicialização da aplicação.

### Teste integrado entre execuções

Foi realizado um cenário utilizando quatro processos Java independentes.

| Execução | Operação |
|---|---|
| 1ª | Inicialização, cadastro de livro, cadastro de usuário e empréstimo |
| 2ª | Recuperação dos dados e tentativa de empréstimo duplicado |
| 3ª | Recuperação dos dados e devolução do livro |
| 4ª | Consulta da disponibilidade e do histórico persistido |

O cenário confirmou a recuperação dos registros, a preservação das datas e a manutenção dos relacionamentos entre livros, usuários e empréstimos.

### Observação sobre os testes

Os testes automatizados foram executados através de programas temporários de validação, sem dependências externas.

Os resultados apresentados correspondem às verificações realizadas durante o desenvolvimento. Os programas temporários de teste não integram o código-fonte versionado e os resultados não representam uma medição de cobertura de código.

### Roteiro de validação manual

Para reproduzir o fluxo principal da aplicação:

1. Execute a classe `Main`.
2. Consulte os 20 livros do acervo inicial em uma instalação nova.
3. Cadastre um usuário.
4. Tente cadastrar novamente o mesmo e-mail.
5. Pesquise um livro disponível.
6. Realize um empréstimo para o usuário cadastrado.
7. Consulte os empréstimos ativos.
8. Tente emprestar novamente o mesmo livro.
9. Encerre e reinicie a aplicação.
10. Verifique a permanência do empréstimo.
11. Realize a devolução.
12. Consulte a disponibilidade do livro.
13. Consulte o histórico de movimentações.
14. Reinicie a aplicação e verifique a permanência dos registros.

## Escopo e limitações

A aplicação foi desenvolvida para execução local em console, com armazenamento em arquivo binário e utilização por uma única instância de execução por vez.

O projeto possui as seguintes delimitações:

- Persistência local através da serialização Java.
- Ausência de banco de dados externo.
- Ausência de autenticação e níveis de acesso.
- Ausência de controle de multas e prazos.
- Ausência de reservas.
- Ausência de controle individual de exemplares idênticos.
- Ausência de sincronização entre processos concorrentes.
- Ausência de interface gráfica ou API HTTP.
- Dados de usuários armazenados localmente sem criptografia.

Essas delimitações refletem o escopo acadêmico estabelecido para a aplicação.

O arquivo de persistência, os arquivos compilados e as configurações locais da IDE são excluídos do versionamento através do `.gitignore`.

## Autor

**André**

Projeto desenvolvido durante a formação em Desenvolvimento Back-End Java da EBAC.

[GitHub — AndreRocksz](https://github.com/AndreRocksz)