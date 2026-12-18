package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public final class LivroDuplicadoException extends BibliotecaException {

    @Serial
    private static final long serialVersionUID = 1L;

    public LivroDuplicadoException(String titulo, String autor, int anoPublicacao) {
        super("O livro \"" + titulo + "\", de " + autor
                + ", publicado em " + anoPublicacao
                + ", já está cadastrado na biblioteca.");
    }
}