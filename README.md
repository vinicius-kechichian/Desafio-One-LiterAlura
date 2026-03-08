# 📚 Literalura

Aplicação desenvolvida como desafio do programa Oracle Next Education (ONE), com foco em Java, Spring Boot e persistência de dados.

## 📌 Descrição

O Literalura é uma aplicação Java desenvolvida com Spring Boot que consome uma API pública de livros, permitindo buscar livros por autor, salvar dados no banco de dados e exibir estatísticas sobre autores e idiomas.

O projeto foi desenvolvido como parte do programa Oracle Next Education (ONE) em parceria com a Alura, com foco em Java, Spring Boot, JPA e consumo de APIs externas.

## 🚀 Funcionalidades

### 🔎 1. Buscar livro por autor
- Consome uma API pública de livros.
- Permite buscar livros digitando o nome do autor.
- Exibe título, autor e número de downloads.
- Salva livro e autor no banco de dados.

---

### 💾 2. Persistência em Banco de Dados
- Armazena livros e autores utilizando JPA.
- Relacionamento entre entidades:
  - Um autor pode ter vários livros.
  - Um livro pertence a um autor.

---

### 👤 3. Listar autores cadastrados
- Exibe todos os autores salvos no banco.
- Mostra:
  - Nome
  - Ano de nascimento
  - Ano de falecimento

---

### 📅 4. Listar autores vivos em determinado ano
- Permite informar um ano.
- Retorna autores que estavam vivos naquele período.
- Utiliza:
  - Derived queries
  - Streams para aplicar regra de negócio

---

### 🌎 5. Exibir quantidade de livros por idioma
- Permite escolher um idioma (ex: Português ou Inglês).
- Exibe a quantidade de livros salvos no banco para aquele idioma.
- Implementado com derived query:
  - `countByIdioma(String idioma)`

---

### 🛡️ 6. Tratamento de erros de entrada
- Validação de dados digitados pelo usuário.
- Prevenção de erros como `InputMismatchException`.
- Tratamento para opções inválidas no menu.

---

### 🔄 7. Menu interativo via console

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Data JPA
- Hibernate
- Banco de Dados relacional
- Maven
- Consumo de API REST
- Streams API

---

## ⚙️ Como Executar o Projeto

1. Clone este repositório:
   ```bash
   git clone https://github.com/seu-usuario/nome-do-repositorio.git
- Sistema interativo com múltiplas opções.
- Estrutura de repetição até o usuário escolher sair.
