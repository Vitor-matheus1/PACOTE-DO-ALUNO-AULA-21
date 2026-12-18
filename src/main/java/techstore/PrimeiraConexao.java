package techstore;

import techstore.util.ConnectionFactory;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 * Exemplo direto da Aula 21 (Desafio Intermediario):
 * estabelece conexao, executa SELECT parametrizado e exibe o ResultSet.
 */
public class PrimeiraConexao {
    public static void main(String[] args) {
        String sql = "SELECT id, nome, estoque FROM produtos WHERE estoque >= ? ORDER BY id";

        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement consulta = conexao.prepareStatement(sql)) {

            consulta.setInt(1, 0);

            try (ResultSet resultado = consulta.executeQuery()) {
                System.out.println("Conexao estabelecida com sucesso!");
                System.out.println("ID | NOME | ESTOQUE");
                while (resultado.next()) {
                    System.out.println(
                            resultado.getInt("id") + " | "
                                    + resultado.getString("nome") + " | "
                                    + resultado.getInt("estoque")
                    );
                }
            }
        } catch (IllegalStateException e) {
            System.out.println("Configuracao pendente: " + e.getMessage());
        } catch (SQLException erro) {
            System.out.println("Falha no acesso ao banco: " + erro.getMessage());
        }
    }
}
