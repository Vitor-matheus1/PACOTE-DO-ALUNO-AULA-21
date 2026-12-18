# UC12 - Aula 21: Java JDBC e Primeira Conexão com MySQL (TechStore)

**Aluno:** Vitor Matheus Menezes de Araújo  
**Turma:** 14330  
**GitHub:** https://github.com/Vitor-matheus1  

## 1. Estrutura do Projeto (Maven)

```text
Pacote_Aluno_Aula21/
├── pom.xml
├── README.md
├── sql/
│   └── techstore_aula21.sql
└── src/
    └── main/
        └── java/
            └── techstore/
                ├── Main.java
                ├── PrimeiraConexao.java
                ├── model/
                │   └── Produto.java
                ├── util/
                │   └── ConnectionFactory.java
                └── dao/
                    └── ProdutoDAO.java
```

## 2. Pré-requisitos

- **JDK 17+**
- **Maven**
- **MySQL Server 8.0+** (e MySQL Workbench para executar o script inicial)

## 3. Como Configurar o Banco de Dados

1. Abra o MySQL Workbench e execute o arquivo `sql/techstore_aula21.sql`.
2. Ele criará o banco `techstore_aula21`, a tabela `produtos` (com `CHECK (estoque >= 0)`) e inserirá 3 produtos iniciais: `Mouse`, `Teclado` e `Monitor`.

## 4. Segurança: Variáveis de Ambiente

Por segurança, **nenhuma senha fica salva no código ou no GitHub**. Configure as variáveis `DB_USER` e `DB_PASSWORD` no terminal antes de executar:

**No PowerShell (Windows):**
```powershell
$env:DB_USER="seu_usuario"
$env:DB_PASSWORD="sua_senha"
```

**No CMD (Windows):**
```cmd
set DB_USER=seu_usuario
set DB_PASSWORD=sua_senha
```

## 5. Como Compilar e Executar com Maven

Na raiz da pasta `Pacote_Aluno_Aula21`:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="techstore.PrimeiraConexao"
```

Para executar a versão com `ProdutoDAO`:

```bash
mvn exec:java -Dexec.mainClass="techstore.Main"
```

*(Você também pode executar diretamente pelo botão **Run** no VS Code com as extensões de Java e Maven.)*

## 6. Boas Práticas Aplicadas

- **`PreparedStatement`**: evita SQL Injection usando marcadores `?`.
- **`try-with-resources`**: fecha automaticamente `Connection`, `PreparedStatement` e `ResultSet`.
- **`ConnectionFactory`**: isola a criação de conexões fora da View Swing e dos Controllers.
- **`ProdutoDAO`**: separa as operações de banco (`INSERT` e `SELECT`) das regras do domínio (`Produto`).
