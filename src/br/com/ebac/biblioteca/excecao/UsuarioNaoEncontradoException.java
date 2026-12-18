package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class UsuarioNaoEncontradoException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public UsuarioNaoEncontradoException(String email) {
        super("Nenhum usuário foi encontrado com o e-mail \"" + email + "\".");
    }
}