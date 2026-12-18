package br.com.ebac.biblioteca.modelo;

import br.com.ebac.biblioteca.util.Validador;

import java.io.Serial;
import java.io.Serializable;

public final class Usuario implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String nome;
    private final String email;

    public Usuario(String nome, String email) {
        this.nome = Validador.validarNome(nome);
        this.email = Validador.validarEmail(email);
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof Usuario outroUsuario)) {
            return false;
        }

        return email.equals(outroUsuario.email);
    }

    @Override
    public int hashCode() {
        return email.hashCode();
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nome='" + nome + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}