package techstore.dao;

import techstore.model.Produto;
import techstore.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * DAO persistente com JDBC, PreparedStatement e try-with-resources.
 */
public class ProdutoDAO {

    public void inserir(Produto produto) throws SQLException {
        String sql = "INSERT INTO produtos (nome, estoque) VALUES (?, ?)";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement comando = conexao.prepareStatement(sql)) {

            comando.setString(1, produto.getNome());
            comando.setInt(2, produto.getEstoque());
            comando.executeUpdate();
        }
    }

    public List<Produto> listarPorEstoqueMinimo(int estoqueMinimo) throws SQLException {
        List<Produto> produtos = new ArrayList<>();
        String sql = "SELECT id, nome, estoque FROM produtos WHERE estoque >= ? ORDER BY id";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement consulta = conexao.prepareStatement(sql)) {

            consulta.setInt(1, estoqueMinimo);

            try (ResultSet resultado = consulta.executeQuery()) {
                while (resultado.next()) {
                    produtos.add(new Produto(
                            resultado.getInt("id"),
                            resultado.getString("nome"),
                            resultado.getInt("estoque")
                    ));
                }
            }
        }
        return produtos;
    }
}
