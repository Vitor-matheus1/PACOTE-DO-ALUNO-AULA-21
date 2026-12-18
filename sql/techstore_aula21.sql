CREATE DATABASE IF NOT EXISTS techstore_aula21;
USE techstore_aula21;

CREATE TABLE IF NOT EXISTS produtos (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    estoque INT NOT NULL,
    CONSTRAINT chk_estoque CHECK (estoque >= 0)
);

-- Inserção inicial de produtos (3 registros para o Desafio Intermediário)
INSERT INTO produtos (nome, estoque) VALUES
    ('Mouse', 10),
    ('Teclado', 5),
    ('Monitor', 8);

SELECT id, nome, estoque FROM produtos ORDER BY id;
