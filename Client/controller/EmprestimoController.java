package controller;

import model.Emprestimo;
import model.EmprestimoDAO;
import java.util.List;

public class EmprestimoController {
    private EmprestimoDAO emprestimoDAO;

    public EmprestimoController() {
        this.emprestimoDAO = new EmprestimoDAO();
    }

    public boolean inserir(Emprestimo emprestimo) {
        return emprestimoDAO.inserir(emprestimo);
    }

    public boolean excluir(int id) {
        return emprestimoDAO.excluir(id);
    }

    public List<Emprestimo> listarTodos() {
        return emprestimoDAO.listarTodos();
    }

    public Emprestimo buscarPorId(int id) {
        return emprestimoDAO.buscarPorId(id);
    }

    public List<Emprestimo> buscarPorUsuario(int idUsuario) {
        return emprestimoDAO.buscarPorUsuario(idUsuario);
    }

    public List<Emprestimo> buscarPorLivro(int idLivro) {
        return emprestimoDAO.buscarPorLivro(idLivro);
    }
}
