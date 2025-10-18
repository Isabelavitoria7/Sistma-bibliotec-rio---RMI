package controller;

import model.Usuario;
import model.UsuarioDAO;
import java.util.List;

public class UsuarioController {
    private UsuarioDAO usuarioDAO;

    public UsuarioController() {
        this.usuarioDAO = new UsuarioDAO();
    }

    public boolean inserir(Usuario usuario) {
        return usuarioDAO.inserir(usuario);
    }

    public boolean atualizar(Usuario usuario) {
        return usuarioDAO.atualizar(usuario);
    }

    public boolean excluir(int id) {
        return usuarioDAO.excluir(id);
    }

    public List<Usuario> listarTodos() {
        return usuarioDAO.listarTodos();
    }

    public Usuario buscarPorId(int id) {
        return usuarioDAO.buscarPorId(id);
    }

    public List<Usuario> buscarPorNome(String nome) {
        return usuarioDAO.buscarPorNome(nome);
    }
}
