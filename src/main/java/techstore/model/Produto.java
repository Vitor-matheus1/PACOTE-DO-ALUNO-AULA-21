package techstore.model;

public class Produto {
    private int id;
    private String nome;
    private int estoque;

    public Produto(String nome, int estoque) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto nao pode ser vazio.");
        }
        if (estoque < 0) {
            throw new IllegalArgumentException("Estoque nao pode ser negativo.");
        }
        this.nome = nome.trim();
        this.estoque = estoque;
    }

    public Produto(int id, String nome, int estoque) {
        this(nome, estoque);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public int getEstoque() {
        return estoque;
    }

    @Override
    public String toString() {
        return id + " | " + nome + " | " + estoque;
    }
}
