package controller;

import model.Autor;
import model.AutorDAO;
import java.util.List;

public class AutorController {
    private AutorDAO autorDAO;

    public AutorController() {
        this.autorDAO = new AutorDAO();
    }

    public boolean inserir(Autor autor) {
        return autorDAO.inserir(autor);
    }

    public List<Autor> listarTodos() {
        return autorDAO.listarTodos();
    }

    public boolean atualizar(Autor autor) {
        return autorDAO.atualizar(autor);
    }

    public boolean excluir(int id) {
        return autorDAO.excluir(id);
    }

    public Autor buscarPorId(int id) {
        return autorDAO.buscarPorId(id);
    }

    public List<Autor> buscarPorNome(String nome) {
        return autorDAO.buscarPorNome(nome);
    }
}
