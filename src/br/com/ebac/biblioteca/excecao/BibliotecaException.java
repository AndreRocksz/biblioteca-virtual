package br.com.ebac.biblioteca.excecao;

import java.io.Serial;

public abstract class BibliotecaException extends Exception {

    @Serial
    private static final long serialVersionUID = 1L;

    protected BibliotecaException(String mensagem) {
        super(mensagem);
    }
}