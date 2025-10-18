package model;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EmprestimoDAO {

    public boolean inserir(Emprestimo emprestimo) {
        String sql = "INSERT INTO emprestimos (id_usuario, id_livro, data_emprestimo, data_devolucao) VALUES (?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setInt(1, emprestimo.getIdUsuario());
            stmt.setInt(2, emprestimo.getIdLivro());
            if (emprestimo.getDataEmprestimo() != null) {
                stmt.setDate(3, Date.valueOf(emprestimo.getDataEmprestimo()));
            } else {
                stmt.setDate(3, null);
            }
            if (emprestimo.getDataDevolucao() != null) {
                stmt.setDate(4, Date.valueOf(emprestimo.getDataDevolucao()));
            } else {
                stmt.setDate(4, null);
            }

            int result = stmt.executeUpdate();
            if (result > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        emprestimo.setId(generatedKeys.getInt(1));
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

    public boolean excluir(int id) {
        String sql = "DELETE FROM emprestimos WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Emprestimo> listarTodos() {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos";

        try (Connection conn = DatabaseConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Emprestimo emp = new Emprestimo();
                emp.setId(rs.getInt("id"));
                emp.setIdUsuario(rs.getInt("id_usuario"));
                emp.setIdLivro(rs.getInt("id_livro"));
                Date dataEmp = rs.getDate("data_emprestimo");
                if (dataEmp != null) {
                    emp.setDataEmprestimo(dataEmp.toLocalDate());
                }
                Date dataDev = rs.getDate("data_devolucao");
                if (dataDev != null) {
                    emp.setDataDevolucao(dataDev.toLocalDate());
                }
                emprestimos.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emprestimos;
    }

    public Emprestimo buscarPorId(int id) {
        String sql = "SELECT * FROM emprestimos WHERE id = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Emprestimo emp = new Emprestimo();
                emp.setId(rs.getInt("id"));
                emp.setIdUsuario(rs.getInt("id_usuario"));
                emp.setIdLivro(rs.getInt("id_livro"));
                Date dataEmp = rs.getDate("data_emprestimo");
                if (dataEmp != null) {
                    emp.setDataEmprestimo(dataEmp.toLocalDate());
                }
                Date dataDev = rs.getDate("data_devolucao");
                if (dataDev != null) {
                    emp.setDataDevolucao(dataDev.toLocalDate());
                }
                return emp;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public List<Emprestimo> buscarPorUsuario(int idUsuario) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE id_usuario = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idUsuario);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Emprestimo emp = new Emprestimo();
                emp.setId(rs.getInt("id"));
                emp.setIdUsuario(rs.getInt("id_usuario"));
                emp.setIdLivro(rs.getInt("id_livro"));
                Date dataEmp = rs.getDate("data_emprestimo");
                if (dataEmp != null) {
                    emp.setDataEmprestimo(dataEmp.toLocalDate());
                }
                Date dataDev = rs.getDate("data_devolucao");
                if (dataDev != null) {
                    emp.setDataDevolucao(dataDev.toLocalDate());
                }
                emprestimos.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emprestimos;
    }

    public List<Emprestimo> buscarPorLivro(int idLivro) {
        List<Emprestimo> emprestimos = new ArrayList<>();
        String sql = "SELECT * FROM emprestimos WHERE id_livro = ?";

        try (Connection conn = DatabaseConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, idLivro);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                Emprestimo emp = new Emprestimo();
                emp.setId(rs.getInt("id"));
                emp.setIdUsuario(rs.getInt("id_usuario"));
                emp.setIdLivro(rs.getInt("id_livro"));
                Date dataEmp = rs.getDate("data_emprestimo");
                if (dataEmp != null) {
                    emp.setDataEmprestimo(dataEmp.toLocalDate());
                }
                Date dataDev = rs.getDate("data_devolucao");
                if (dataDev != null) {
                    emp.setDataDevolucao(dataDev.toLocalDate());
                }
                emprestimos.add(emp);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emprestimos;
    }
}
