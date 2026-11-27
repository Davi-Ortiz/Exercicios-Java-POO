# Biblioteca Persistente — Aula 13

Extensão do projeto Biblioteca da Aula 12. Os dados são gravados em três CSVs:
- `dados/acervo.csv`
- `dados/usuarios.csv`
- `dados/emprestimos.csv`

O empréstimo grava o código do item e o ID do usuário. Na inicialização, os objetos são carregados primeiro e os empréstimos são reconectados às instâncias correspondentes.

## Execução
Na pasta `BibliotecaPersistente`:
```bash
javac -d out src/model/*.java src/service/*.java src/Main.java
java -cp out Main
```

Os arquivos CSV são criados automaticamente na primeira execução. O menu salva os dados após cada cadastro, empréstimo ou devolução.
