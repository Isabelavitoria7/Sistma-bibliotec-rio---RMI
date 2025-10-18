package model;

import java.io.Serializable;

public class Livro implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nomeLivro;
    private int idAutor;
    private int idCategoria;

    // Construtores
    public Livro() {
    }

    public Livro(String nomeLivro, int idAutor, int idCategoria) {
        this.nomeLivro = nomeLivro;
        this.idAutor = idAutor;
        this.idCategoria = idCategoria;
    }

    public Livro(int id, String nomeLivro, int idAutor, int idCategoria) {
        this.id = id;
        this.nomeLivro = nomeLivro;
        this.idAutor = idAutor;
        this.idCategoria = idCategoria;
    }

    // Getters e setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNomeLivro() {
        return nomeLivro;
    }

    public void setNomeLivro(String nomeLivro) {
        if (nomeLivro == null || nomeLivro.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome do livro não pode ser vazio.");
        }
        if (nomeLivro.length() > 300) {
            throw new IllegalArgumentException("Nome do livro não pode exceder 300 caracteres.");
        }
        this.nomeLivro = nomeLivro;
    }

    public int getIdAutor() {
        return idAutor;
    }

    public void setIdAutor(int idAutor) {
        if (idAutor <= 0) {
            throw new IllegalArgumentException("ID do autor deve ser um valor positivo.");
        }
        this.idAutor = idAutor;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        if (idCategoria <= 0) {
            throw new IllegalArgumentException("ID da categoria deve ser um valor positivo.");
        }
        this.idCategoria = idCategoria;
    }

    @Override
    public String toString() {
        return nomeLivro + " (ID: " + id + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Livro livro = (Livro) obj;
        return id == livro.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
