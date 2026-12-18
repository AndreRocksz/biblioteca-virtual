package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class LivroIndisponivelException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public LivroIndisponivelException(String titulo) {
        super("O livro \"" + titulo + "\" já está emprestado.");
    }
}