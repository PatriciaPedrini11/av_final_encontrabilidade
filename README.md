# NovoSiga

Sistema Web de gestão acadêmica desenvolvido para centralizar e facilitar o gerenciamento de alunos, professores, cursos, disciplinas, produtos, pedidos e relatórios. O projeto também aplica recursos de encontrabilidade para ajudar o usuário a localizar informações e entender sua posição dentro do sistema.

## Integrantes

- **Leticia Nicoleti**
- **Patricia Pedrini**

## Funcionalidades principais

- Cadastro, consulta, edição e exclusão de alunos.
- Cadastro, consulta, edição e exclusão de professores.
- Gerenciamento de cursos e disciplinas.
- Gerenciamento de produtos e imagens.
- Carrinho de compras e pedidos.
- Relatórios acadêmicos e geração de PDF.
- Cadastro, autenticação e controle de acesso de usuários.
- Pesquisa instantânea nas tabelas e nos módulos do painel.
- Breadcrumb (trilha de navegação) nas páginas internas.
- Menu inicial organizado por módulos.

## Recursos de encontrabilidade implementados

### 1. Campo de pesquisa nas listagens

O sistema adiciona automaticamente um campo de pesquisa às páginas que possuem tabelas com registros. Enquanto o usuário digita, as linhas são filtradas imediatamente por qualquer informação visível na tabela, como nome, curso, CPF, telefone ou descrição. No painel principal, o mesmo recurso permite filtrar os cartões pelo título, categoria e descrição do módulo.

O texto é normalizado antes da comparação: letras maiúsculas e minúsculas são tratadas da mesma forma e os acentos são removidos. Assim, uma busca por `Joao` também encontra `João`.

O recurso também:

- mostra quantos registros foram encontrados;
- informa quando não existe resultado;
- atualiza a quantidade de resultados em uma região com `aria-live`;
- usa um rótulo acessível para leitores de tela;
- funciona sem recarregar a página.

Arquivos principais:

- `src/main/resources/static/js/findability.js` — pesquisa nas tabelas;
- `src/main/resources/static/js/module-search.js` — pesquisa dos módulos.

### 2. Breadcrumb (trilha de navegação)

Nas páginas internas, o sistema cria uma trilha de navegação no formato:

`Início / Página atual`

O título da página é obtido do primeiro `h1` ou do cabeçalho `.page-title h2`. O link **Início** permite retornar rapidamente ao painel principal, e `aria-current="page"` identifica semanticamente a página atual.

Esse recurso reduz a desorientação, mostra a posição do usuário na aplicação e oferece um caminho de retorno previsível.

Arquivo principal: `src/main/resources/static/js/findability.js`.

### Recurso complementar: menu de navegação por módulos

A página inicial autenticada organiza as funcionalidades em cartões de módulos: alunos, professores, cursos, disciplinas, produtos, pedidos, consultas e relatórios. Cada cartão possui título, categoria, ícone e descrição, ajudando o usuário a reconhecer rapidamente o destino de cada opção.

Arquivo principal: `src/main/resources/templates/home.html`.

## Tecnologias utilizadas

- Java 17
- Spring Boot 4.1.0
- Spring MVC
- Spring Data JPA / Hibernate
- Spring Security
- Thymeleaf
- PostgreSQL
- HTML5 e CSS3
- JavaScript
- Lombok
- OpenHTMLToPDF / PDFBox
- Maven

## Pré-requisitos

- JDK 17 ou superior compatível com o projeto.
- Maven instalado e disponível no `PATH`.
- PostgreSQL em execução.
- Banco de dados chamado `db_novosiga`.

## Configuração do banco de dados

Crie o banco no PostgreSQL:

```sql
CREATE DATABASE db_novosiga;
```

Confira as configurações em `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/db_novosiga
spring.datasource.username=postgres
spring.datasource.password=123456
spring.jpa.hibernate.ddl-auto=update
```

Por segurança, altere usuário e senha conforme a configuração local antes de publicar o repositório. Em um ambiente real, credenciais devem ser fornecidas por variáveis de ambiente, e não versionadas diretamente.

## Como executar

1. Clone o repositório e entre na pasta do projeto:

   ```bash
   git clone https://github.com/PatriciaPedrini11/av_final_encontrabilidade.git
   cd novosiga_final
   ```

2. Confirme que o PostgreSQL está em execução e que o banco `db_novosiga` existe.

3. Ajuste as credenciais do banco em `application.properties`.

4. Execute a aplicação:

   ```bash
   mvn spring-boot:run
   ```

5. Acesse no navegador:

   ```text
   http://localhost:8080/novosiga
   ```

6. Crie uma conta na tela inicial, faça login e acesse os módulos do sistema.

## Como testar os recursos de encontrabilidade

### Pesquisa

1. Entre no sistema.
2. No painel, pesquise por um módulo, como **Pedidos** ou **Alunos**.
3. Abra uma listagem, por exemplo **Gerenciar Alunos** ou **Gerenciar Produtos**.
4. Digite parte de um nome ou de outro valor exibido na tabela.
5. Observe que somente os resultados correspondentes permanecem visíveis e que o contador é atualizado.
6. Digite um termo inexistente para verificar a mensagem de nenhum resultado.

### Breadcrumb

1. Acesse uma página interna pelo painel principal.
2. Observe a trilha `Início / Página atual` acima do conteúdo.
3. Clique em **Início** para retornar ao painel de módulos.

## Estrutura resumida

```text
src/main/java/com/novosiga/novosiga/
├── controller/   # Rotas e interação com as páginas
├── dto/          # Objetos de transferência de dados
├── entity/       # Entidades JPA
├── repository/   # Acesso ao banco de dados
├── security/     # Autenticação e autorização
└── service/      # Regras de negócio

src/main/resources/
├── static/js/findability.js   # Pesquisa nas tabelas e breadcrumb
├── static/js/module-search.js # Pesquisa dos módulos do painel
├── templates/                # Páginas Thymeleaf
└── application.properties    # Configurações da aplicação
```

