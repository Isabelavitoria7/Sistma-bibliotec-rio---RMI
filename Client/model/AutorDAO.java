package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AutorDAO {

    public boolean inserir(Autor autor) {
        String sql = "INSERT INTO autores (primeiro_nome, segundo_nome, nacionalidade) VALUES (?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, autor.getPrimeiroNome());
            stmt.setString(2, autor.getSegundoNome());
            stmt.setString(3, autor.getNacionalidade());

            int result = stmt.executeUpdate();
            if (result > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        autor.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            System.err.println("Erro SQL ao inserir autor: " + e.getMessage());
            throw new RuntimeException("Erro ao conectar com o banco de dados: " + e.getMessage());
        }
    }

    public List<Autor> listarTodos() {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getInt("id"));
                autor.setPrimeiroNome(rs.getString("primeiro_nome"));
                autor.setSegundoNome(rs.getString("segundo_nome"));
                autor.setNacionalidade(rs.getString("nacionalidade"));
                autores.add(autor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return autores;
    }

    public boolean atualizar(Autor autor) {
        String sql = "UPDATE autores SET primeiro_nome = ?, segundo_nome = ?, nacionalidade = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, autor.getPrimeiroNome());
            stmt.setString(2, autor.getSegundoNome());
            stmt.setString(3, autor.getNacionalidade());
            stmt.setInt(4, autor.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Erro SQL ao atualizar autor: " + e.getMessage());
            throw new RuntimeException("Erro ao conectar com o banco de dados: " + e.getMessage());
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM autores WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Autor buscarPorId(int id) {
        String sql = "SELECT * FROM autores WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getInt("id"));
                autor.setPrimeiroNome(rs.getString("primeiro_nome"));
                autor.setSegundoNome(rs.getString("segundo_nome"));
                autor.setNacionalidade(rs.getString("nacionalidade"));
                return autor;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Autor> buscarPorNome(String nome) {
        List<Autor> autores = new ArrayList<>();
        String sql = "SELECT * FROM autores WHERE primeiro_nome LIKE ? OR segundo_nome LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            String likeNome = "%" + nome + "%";
            stmt.setString(1, likeNome);
            stmt.setString(2, likeNome);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Autor autor = new Autor();
                autor.setId(rs.getInt("id"));
                autor.setPrimeiroNome(rs.getString("primeiro_nome"));
                autor.setSegundoNome(rs.getString("segundo_nome"));
                autor.setNacionalidade(rs.getString("nacionalidade"));
                autores.add(autor);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return autores;
    }
}
