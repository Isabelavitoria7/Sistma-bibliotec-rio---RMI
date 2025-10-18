package rmi;

import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class InterfaceImplementacao extends UnicastRemoteObject implements Interface {

    private int contador;

    // Conexão com banco
    private Connection conexao;

    public InterfaceImplementacao() throws RemoteException {
        contador = 0;
        try {
            conexao = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/sdnoturno", "root", ""); // ajuste usuário/senha
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @Override
    public int incrementar() throws RemoteException {
        contador++;
        return contador;
    }

    @Override
    public List<String> listarLivros() throws RemoteException {
        List<String> livros = new ArrayList<>();
        try {
            Statement stmt = conexao.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM livro");
            while (rs.next()) {
                livros.add(rs.getInt("idlivro") + " - " + rs.getString("titulo") + " - " + rs.getString("autor"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return livros;
    }

    @Override
    public void adicionarLivro(String titulo, String autor) throws RemoteException {
        try {
            PreparedStatement ps = conexao.prepareStatement("INSERT INTO livro(titulo, autor) VALUES (?, ?)");
            ps.setString(1, titulo);
            ps.setString(2, autor);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
