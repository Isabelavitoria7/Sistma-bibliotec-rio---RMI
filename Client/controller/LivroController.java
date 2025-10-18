package controller;

import model.Livro;
import model.LivroDAO;
import java.util.List;

public class LivroController {
    private LivroDAO livroDAO;

    public LivroController() {
        this.livroDAO = new LivroDAO();
    }

    public boolean inserir(Livro livro) {
        return livroDAO.inserir(livro);
    }

    public boolean atualizar(Livro livro) {
        return livroDAO.atualizar(livro);
    }

    public boolean excluir(int id) {
        return livroDAO.excluir(id);
    }

    public List<Livro> listarTodos() {
        return livroDAO.listarTodos();
    }

    public Livro buscarPorId(int id) {
        return livroDAO.buscarPorId(id);
    }

    public List<Livro> buscarPorAutor(int idAutor) {
        return livroDAO.buscarPorAutor(idAutor);
    }

    public List<Livro> buscarPorCategoria(int idCategoria) {
        return livroDAO.buscarPorCategoria(idCategoria);
    }
}
