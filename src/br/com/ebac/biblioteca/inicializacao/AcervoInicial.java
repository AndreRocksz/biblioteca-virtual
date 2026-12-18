package br.com.ebac.biblioteca.inicializacao;

import br.com.ebac.biblioteca.modelo.Livro;

import java.util.HashSet;
import java.util.List;


public final class AcervoInicial {

    private AcervoInicial() {
    }

    public static List<Livro> criarLivros() {
        List<Livro> livros = List.of(
                new Livro("A Guerra dos Tronos", "George R. R. Martin", 1996),
                new Livro("A Fúria dos Reis", "George R. R. Martin", 1998),
                new Livro("A Tormenta de Espadas", "George R. R. Martin", 2000),
                new Livro("O Festim dos Corvos", "George R. R. Martin", 2005),
                new Livro("A Dança dos Dragões", "George R. R. Martin", 2011),
                new Livro("O Cavaleiro dos Sete Reinos", "George R. R. Martin", 2015),
                new Livro("Fogo & Sangue", "George R. R. Martin", 2018),

                new Livro("A Cor que Caiu do Espaço", "H. P. Lovecraft", 1927),
                new Livro("O Chamado de Cthulhu", "H. P. Lovecraft", 1928),
                new Livro("O Horror de Dunwich", "H. P. Lovecraft", 1929),
                new Livro("Um Sussurro nas Trevas", "H. P. Lovecraft", 1931),
                new Livro("Nas Montanhas da Loucura", "H. P. Lovecraft", 1936),
                new Livro("A Sombra sobre Innsmouth", "H. P. Lovecraft", 1936),

                new Livro("O Pescador", "John Langan", 2016),
                new Livro("A Balada do Black Tom", "Victor LaValle", 2016),
                new Livro("Território Lovecraft", "Matt Ruff", 2016),

                new Livro("Duna", "Frank Herbert", 1965),
                new Livro("O Iluminado", "Stephen King", 1977),
                new Livro("It: A Coisa", "Stephen King", 1986),
                new Livro("Jurassic Park", "Michael Crichton", 1990)
        );

        if (new HashSet<>(livros).size() != livros.size()) {
            throw new IllegalStateException(
                    "O acervo inicial contém livros duplicados."
            );
        }

        return livros;
    }
}
