package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public boolean inserir(Usuario usuario) {
        String sql = "INSERT INTO usuarios (primeiro_nome, segundo_nome, endereco, num_telefone, email, cidade, estado, data_nascimento) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, usuario.getPrimeiroNome());
            stmt.setString(2, usuario.getSegundoNome());
            stmt.setString(3, usuario.getEndereco());
            stmt.setString(4, usuario.getNumTelefone());
            stmt.setString(5, usuario.getEmail());
            stmt.setString(6, usuario.getCidade());
            stmt.setString(7, usuario.getEstado());
            if (usuario.getDataNascimento() != null) {
                stmt.setDate(8, java.sql.Date.valueOf(usuario.getDataNascimento()));
            } else {
                stmt.setDate(8, null);
            }

            int result = stmt.executeUpdate();
            if (result > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        usuario.setId(generatedKeys.getInt(1));
                    }
                }
                return true;
            }
            return false;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Usuario> listarTodos() {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setPrimeiroNome(rs.getString("primeiro_nome"));
                usuario.setSegundoNome(rs.getString("segundo_nome"));
                usuario.setEndereco(rs.getString("endereco"));
                usuario.setNumTelefone(rs.getString("num_telefone"));
                usuario.setEmail(rs.getString("email"));
                usuario.setCidade(rs.getString("cidade"));
                usuario.setEstado(rs.getString("estado"));
                Date dataNasc = rs.getDate("data_nascimento");
                if (dataNasc != null) {
                    usuario.setDataNascimento(dataNasc.toLocalDate());
                }
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }

    public boolean atualizar(Usuario usuario) {
        String sql = "UPDATE usuarios SET primeiro_nome = ?, segundo_nome = ?, endereco = ?, num_telefone = ?, email = ?, cidade = ?, estado = ?, data_nascimento = ? WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, usuario.getPrimeiroNome());
            stmt.setString(2, usuario.getSegundoNome());
            stmt.setString(3, usuario.getEndereco());
            stmt.setString(4, usuario.getNumTelefone());
            stmt.setString(5, usuario.getEmail());
            stmt.setString(6, usuario.getCidade());
            stmt.setString(7, usuario.getEstado());
            if (usuario.getDataNascimento() != null) {
                stmt.setDate(8, java.sql.Date.valueOf(usuario.getDataNascimento()));
            } else {
                stmt.setDate(8, null);
            }
            stmt.setInt(9, usuario.getId());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean excluir(int id) {
        String sql = "DELETE FROM usuarios WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public Usuario buscarPorId(int id) {
        String sql = "SELECT * FROM usuarios WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setPrimeiroNome(rs.getString("primeiro_nome"));
                usuario.setSegundoNome(rs.getString("segundo_nome"));
                usuario.setEndereco(rs.getString("endereco"));
                usuario.setNumTelefone(rs.getString("num_telefone"));
                usuario.setEmail(rs.getString("email"));
                usuario.setCidade(rs.getString("cidade"));
                usuario.setEstado(rs.getString("estado"));
                Date dataNasc = rs.getDate("data_nascimento");
                if (dataNasc != null) {
                    usuario.setDataNascimento(dataNasc.toLocalDate());
                }
                return usuario;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Usuario> buscarPorNome(String nome) {
        List<Usuario> usuarios = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE primeiro_nome LIKE ? OR segundo_nome LIKE ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            String likeNome = "%" + nome + "%";
            stmt.setString(1, likeNome);
            stmt.setString(2, likeNome);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Usuario usuario = new Usuario();
                usuario.setId(rs.getInt("id"));
                usuario.setPrimeiroNome(rs.getString("primeiro_nome"));
                usuario.setSegundoNome(rs.getString("segundo_nome"));
                usuario.setEndereco(rs.getString("endereco"));
                usuario.setNumTelefone(rs.getString("num_telefone"));
                usuario.setEmail(rs.getString("email"));
                usuario.setCidade(rs.getString("cidade"));
                usuario.setEstado(rs.getString("estado"));
                Date dataNasc = rs.getDate("data_nascimento");
                if (dataNasc != null) {
                    usuario.setDataNascimento(dataNasc.toLocalDate());
                }
                usuarios.add(usuario);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return usuarios;
    }
}
