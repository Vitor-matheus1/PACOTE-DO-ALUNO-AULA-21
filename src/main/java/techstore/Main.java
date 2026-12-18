package techstore;

import techstore.dao.ProdutoDAO;
import techstore.model.Produto;

import java.sql.SQLException;
import java.util.List;

/**
 * Demonstracao do Desafio Avancado utilizando ProdutoDAO + MVC.
 */
public class Main {
    public static void main(String[] args) {
        ProdutoDAO produtoDAO = new ProdutoDAO();

        try {
            // Exemplo de insercao parametrizada (descomente para testar novo registro)
            // produtoDAO.inserir(new Produto("Headset Gamer", 12));

            List<Produto> produtos = produtoDAO.listarPorEstoqueMinimo(0);
            System.out.println("=== CATALOGO PERSISTENTE TECHSTORE ===");
            for (Produto p : produtos) {
                System.out.println(p);
            }
        } catch (IllegalStateException e) {
            System.out.println("Configuracao pendente: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Falha no acesso ao banco: " + e.getMessage());
        }
    }
}
