package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class LivroNaoEmprestadoException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public LivroNaoEmprestadoException(String titulo) {
        super("O livro \"" + titulo + "\" não possui um empréstimo ativo.");
    }
}