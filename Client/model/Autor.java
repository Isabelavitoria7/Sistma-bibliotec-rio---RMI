package model;

import java.io.Serializable;

public class Autor implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String primeiroNome;
    private String segundoNome;
    private String nacionalidade;

    // Construtores
    public Autor() {
    }

    public Autor(String primeiroNome, String segundoNome, String nacionalidade) {
        setPrimeiroNome(primeiroNome);
        setSegundoNome(segundoNome);
        this.nacionalidade = nacionalidade;
    }

    public Autor(int id, String primeiroNome, String segundoNome, String nacionalidade) {
        this.id = id;
        setPrimeiroNome(primeiroNome);
        setSegundoNome(segundoNome);
        this.nacionalidade = nacionalidade;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPrimeiroNome() {
        return primeiroNome;
    }

    public void setPrimeiroNome(String primeiroNome) {
        if (primeiroNome == null || primeiroNome.trim().isEmpty()) {
            throw new IllegalArgumentException("Primeiro nome não pode ser vazio.");
        }
        if (primeiroNome.length() > 100) {
            throw new IllegalArgumentException("Primeiro nome não pode exceder 100 caracteres.");
        }
        this.primeiroNome = primeiroNome;
    }

    public String getSegundoNome() {
        return segundoNome;
    }

    public void setSegundoNome(String segundoNome) {
        if (segundoNome == null || segundoNome.trim().isEmpty()) {
            throw new IllegalArgumentException("Segundo nome não pode ser vazio.");
        }
        if (segundoNome.length() > 200) {
            throw new IllegalArgumentException("Segundo nome não pode exceder 200 caracteres.");
        }
        this.segundoNome = segundoNome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        if (nacionalidade != null && nacionalidade.length() > 100) {
            throw new IllegalArgumentException("Nacionalidade não pode exceder 100 caracteres.");
        }
        this.nacionalidade = nacionalidade;
    }

    @Override
    public String toString() {
        return primeiroNome + " " + segundoNome + (nacionalidade != null ? " - " + nacionalidade : "");
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Autor autor = (Autor) obj;
        return id == autor.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
