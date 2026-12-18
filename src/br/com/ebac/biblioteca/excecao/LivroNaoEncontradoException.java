package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class LivroNaoEncontradoException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public LivroNaoEncontradoException(String titulo) {
        super("Nenhum livro foi encontrado com o título \"" + titulo + "\".");
    }
}