package model;

import java.io.Serializable;
import java.time.LocalDate;

public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    private int id;
    private String primeiroNome;
    private String segundoNome;
    private String endereco;
    private String numTelefone;
    private String email;
    private String cidade;
    private String estado;
    private LocalDate dataNascimento;

    // Construtores
    public Usuario() {
    }

    public Usuario(String primeiroNome, String segundoNome, String endereco, String numTelefone, String email,
            String cidade, String estado, LocalDate dataNascimento) {
        setPrimeiroNome(primeiroNome);
        setSegundoNome(segundoNome);
        setEndereco(endereco);
        setNumTelefone(numTelefone);
        setEmail(email);
        setCidade(cidade);
        setEstado(estado);
        this.dataNascimento = dataNascimento;
    }

    public Usuario(int id, String primeiroNome, String segundoNome, String endereco, String numTelefone, String email,
            String cidade, String estado, LocalDate dataNascimento) {
        this.id = id;
        setPrimeiroNome(primeiroNome);
        setSegundoNome(segundoNome);
        setEndereco(endereco);
        setNumTelefone(numTelefone);
        setEmail(email);
        setCidade(cidade);
        setEstado(estado);
        this.dataNascimento = dataNascimento;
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

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        if (endereco == null || endereco.trim().isEmpty()) {
            throw new IllegalArgumentException("Endereço não pode ser vazio.");
        }
        if (endereco.length() > 200) {
            throw new IllegalArgumentException("Endereço não pode exceder 200 caracteres.");
        }
        this.endereco = endereco;
    }

    public String getNumTelefone() {
        return numTelefone;
    }

    public void setNumTelefone(String numTelefone) {
        if (numTelefone == null || numTelefone.trim().isEmpty()) {
            throw new IllegalArgumentException("Número de telefone não pode ser vazio.");
        }
        if (numTelefone.length() > 100) {
            throw new IllegalArgumentException("Número de telefone não pode exceder 100 caracteres.");
        }
        this.numTelefone = numTelefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email não pode ser vazio.");
        }
        if (email.length() > 200) {
            throw new IllegalArgumentException("Email não pode exceder 200 caracteres.");
        }
        this.email = email;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        if (cidade == null || cidade.trim().isEmpty()) {
            throw new IllegalArgumentException("Cidade não pode ser vazia.");
        }
        if (cidade.length() > 100) {
            throw new IllegalArgumentException("Cidade não pode exceder 100 caracteres.");
        }
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.trim().isEmpty()) {
            throw new IllegalArgumentException("Estado não pode ser vazio.");
        }
        if (estado.length() > 100) {
            throw new IllegalArgumentException("Estado não pode exceder 100 caracteres.");
        }
        this.estado = estado;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    @Override
    public String toString() {
        return primeiroNome + " " + segundoNome + " - " + email;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null || getClass() != obj.getClass())
            return false;
        Usuario usuario = (Usuario) obj;
        return id == usuario.id;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }
}
