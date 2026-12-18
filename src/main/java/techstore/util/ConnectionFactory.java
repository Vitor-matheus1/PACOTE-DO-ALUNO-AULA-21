package techstore.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Responsavel por centralizar a criacao de conexoes JDBC com MySQL.
 * As credenciais sao lidas de variaveis de ambiente (DB_USER e DB_PASSWORD)
 * para evitar expor senhas no codigo ou no GitHub.
 */
public final class ConnectionFactory {
    private static final String URL = "jdbc:mysql://localhost:3306/techstore_aula21";

    private ConnectionFactory() {
    }

    public static Connection getConnection() throws SQLException {
        String usuario = System.getenv("DB_USER");
        String senha = System.getenv("DB_PASSWORD");

        if (usuario == null || senha == null) {
            throw new IllegalStateException("Configure as variaveis de ambiente DB_USER e DB_PASSWORD.");
        }

        return DriverManager.getConnection(URL, usuario, senha);
    }
}
