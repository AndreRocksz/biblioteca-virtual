package br.com.ebac.biblioteca.persistencia;

import br.com.ebac.biblioteca.modelo.Emprestimo;
import br.com.ebac.biblioteca.modelo.Livro;
import br.com.ebac.biblioteca.modelo.Usuario;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public final class DadosBiblioteca implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final ArrayList<Livro> livros;
    private final ArrayList<Usuario> usuarios;
    private final ArrayList<Emprestimo> emprestimos;

    public DadosBiblioteca(List<Livro> livros,
                           List<Usuario> usuarios,
                           List<Emprestimo> emprestimos) {

        this.livros = new ArrayList<>(List.copyOf(livros));
        this.usuarios = new ArrayList<>(List.copyOf(usuarios));
        this.emprestimos = new ArrayList<>(List.copyOf(emprestimos));
    }

    public List<Livro> getLivros() {
        return List.copyOf(livros);
    }

    public List<Usuario> getUsuarios() {
        return List.copyOf(usuarios);
    }

    public List<Emprestimo> getEmprestimos() {
        return List.copyOf(emprestimos);
    }
}
