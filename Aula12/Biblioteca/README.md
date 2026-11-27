# Sistema de Biblioteca — Aula 12

Projeto Java de gerenciamento de acervo, usuários e empréstimos.

## Como executar
1. Abra a pasta `src` no VS Code ou importe o projeto em uma IDE.
2. Compile os arquivos Java mantendo a estrutura de pacotes.
3. Execute `Main.java`.

Pelo terminal, a partir da pasta `Biblioteca`:
```bash
javac -d out src/model/*.java src/service/*.java src/Main.java
java -cp out Main
```

## Diagrama de classes
```mermaid
classDiagram
    class ItemAcervo {
      -String codigo
      -String titulo
      -boolean disponivel
    }
    class Usuario {
      -int id
      -String nome
      -double multa
      -boolean ativo
    }
    class Emprestimo {
      -int id
      -ItemAcervo item
      -Usuario usuario
      -LocalDate dataEmprestimo
      -LocalDate dataDevolucaoPrevista
      -LocalDate dataDevolucao
    }
    class BibliotecaService {
      -List~ItemAcervo~ acervo
      -List~Usuario~ usuarios
      -List~Emprestimo~ emprestimos
    }
    BibliotecaService --> ItemAcervo
    BibliotecaService --> Usuario
    BibliotecaService --> Emprestimo
    Emprestimo --> ItemAcervo
    Emprestimo --> Usuario
```

## Regras implementadas
- Não cadastrar dois itens com o mesmo código.
- Não cadastrar dois usuários com o mesmo ID.
- Só emprestar itens disponíveis.
- Usuários inativos ou com multa em aberto não podem realizar empréstimos.
- O empréstimo tem prazo padrão de 7 dias.
- A devolução atualiza a disponibilidade do item.
- Atrasos geram multa de R$ 2,00 por dia.
- É possível pesquisar por parte do título.
- É possível consultar empréstimos em atraso e o histórico de um usuário.
