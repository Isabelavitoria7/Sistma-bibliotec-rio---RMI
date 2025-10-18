package model;

import java.io.Serializable;

public class Categoria implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String nome;

    // Construtores
    public Categoria() {
    }

    public Categoria(String nome) {
        setNome(nome);
    }

    public Categoria(int id, String nome) {
        this.id = id;
        setNome(nome);
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome da categoria não pode ser vazio.");
        }
        if (nome.length() > 100) {
            throw new IllegalArgumentException("Nome da categoria não pode exceder 100 caracteres.");
        }
        this.nome = nome;
    }

    @Override
    public String toString() {
        return nome + " (ID: " + id + ")";
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Categoria categoria = (Categoria) obj;
        return id == categoria.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
