package model;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/BibliotecaDB";
    private static final String USER = "root";
    private static final String PASSWORD = "@Isa3225";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("Tentando conectar ao banco: " + URL);
            Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Conexão estabelecida com sucesso!");
            return conn;
        } catch (ClassNotFoundException e) {
            System.err.println("Driver MySQL não encontrado: " + e.getMessage());
            throw new SQLException("Driver MySQL não encontrado. Verifique se o MySQL Connector/J está no classpath.",
                    e);
        } catch (SQLException e) {
            System.err.println("Erro ao conectar com o banco de dados: " + e.getMessage());
            System.err.println("URL: " + URL);
            System.err.println("Usuário: " + USER);
            throw new SQLException(
                    "Erro ao conectar com o banco de dados. Verifique se o MySQL está rodando e o banco LogisticaDB existe.",
                    e);
        }
    }

    // Método para verificar se a conexão está disponível
    public static boolean isConnectionAvailable() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed() && conn.isValid(2);
        } catch (SQLException e) {
            return false;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
