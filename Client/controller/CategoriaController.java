package controller;

import model.Categoria;
import model.CategoriaDAO;
import java.util.List;

public class CategoriaController {
    private CategoriaDAO categoriaDAO;

    public CategoriaController() {
        this.categoriaDAO = new CategoriaDAO();
    }

    public boolean inserir(Categoria categoria) {
        return categoriaDAO.inserir(categoria);
    }

    public List<Categoria> listarTodos() {
        return categoriaDAO.listarTodos();
    }

    public boolean atualizar(Categoria categoria) {
        return categoriaDAO.atualizar(categoria);
    }

    public boolean excluir(int id) {
        return categoriaDAO.excluir(id);
    }

    public Categoria buscarPorId(int id) {
        return categoriaDAO.buscarPorId(id);
    }

    public List<Categoria> buscarPorNome(String nome) {
        return categoriaDAO.buscarPorNome(nome);
    }
}
