package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class UsuarioDuplicadoException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public UsuarioDuplicadoException(String email) {
        super("Já existe um usuário cadastrado com o e-mail \"" + email + "\".");
    }
}