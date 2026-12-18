package br.com.ebac.biblioteca.modelo;

import br.com.ebac.biblioteca.util.NormalizadorTexto;
import br.com.ebac.biblioteca.util.Validador;

import java.io.Serial;
import java.io.Serializable;
import java.util.Objects;

public final class Livro implements Serializable, Comparable<Livro> {

    @Serial
    private static final long serialVersionUID = 1L;

    private final String titulo;
    private final String autor;
    private final int anoPublicacao;

    public Livro(String titulo, String autor, int anoPublicacao) {
        this.titulo = Validador.validarTitulo(titulo);
        this.autor = Validador.validarAutor(autor);
        this.anoPublicacao = Validador.validarAnoPublicacao(anoPublicacao);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    private String obterTituloParaComparacao() {
        return NormalizadorTexto.normalizarParaComparacao(titulo);
    }

    private String obterAutorParaComparacao() {
        return NormalizadorTexto.normalizarParaComparacao(autor);
    }

    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }

        if (!(objeto instanceof Livro outroLivro)) {
            return false;
        }

        return anoPublicacao == outroLivro.anoPublicacao
                && obterTituloParaComparacao().equals(
                        outroLivro.obterTituloParaComparacao())
                && obterAutorParaComparacao().equals(
                        outroLivro.obterAutorParaComparacao());
    }

    @Override
    public int hashCode() {
        return Objects.hash(obterTituloParaComparacao(),
                obterAutorParaComparacao(),
                anoPublicacao
        );
    }

    @Override
    public int compareTo(Livro outroLivro) {
        int comparacaoTitulo = obterTituloParaComparacao()
                .compareTo(outroLivro.obterTituloParaComparacao());

        if (comparacaoTitulo != 0) {
            return comparacaoTitulo;
        }

        int comparacaoAutor = obterAutorParaComparacao()
                .compareTo(outroLivro.obterAutorParaComparacao());

        if (comparacaoAutor != 0) {
            return comparacaoAutor;
        }

        return Integer.compare(anoPublicacao, outroLivro.anoPublicacao);
    }

    @Override
    public String toString() {
        return "Livro{" +
                "titulo='" + titulo + '\'' +
                ", autor='" + autor + '\'' +
                ", anoPublicacao=" + anoPublicacao +
                '}';
    }
}
