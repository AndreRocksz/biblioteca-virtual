package br.com.ebac.biblioteca.servico;

import br.com.ebac.biblioteca.excecao.LivroDuplicadoException;
import br.com.ebac.biblioteca.excecao.LivroIndisponivelException;
import br.com.ebac.biblioteca.excecao.LivroNaoEmprestadoException;
import br.com.ebac.biblioteca.excecao.LivroNaoEncontradoException;
import br.com.ebac.biblioteca.excecao.UsuarioNaoEncontradoException;
import br.com.ebac.biblioteca.excecao.UsuarioDuplicadoException;
import br.com.ebac.biblioteca.modelo.Emprestimo;
import br.com.ebac.biblioteca.modelo.Livro;
import br.com.ebac.biblioteca.modelo.Usuario;
import br.com.ebac.biblioteca.persistencia.DadosBiblioteca;
import br.com.ebac.biblioteca.persistencia.PersistenciaBiblioteca;
import br.com.ebac.biblioteca.util.NormalizadorTexto;
import br.com.ebac.biblioteca.util.Validador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public final class Biblioteca {

    private final PersistenciaBiblioteca persistencia;
    private DadosBiblioteca estadoAtual;

    public Biblioteca(PersistenciaBiblioteca persistencia,
                      DadosBiblioteca dadosIniciais) {

        this.persistencia = Objects.requireNonNull(
                persistencia,
                "A persistência da biblioteca é obrigatória."
        );

        this.estadoAtual = Objects.requireNonNull(
                dadosIniciais,
               "Os dados iniciais da biblioteca são obrigatórios."
        );
    }

    public void cadastrarLivro(String titulo, String autor, int anoPublicacao)
            throws LivroDuplicadoException, IOException {

        Livro novoLivro = new Livro(titulo, autor, anoPublicacao);

        List<Livro> livros = estadoAtual.getLivros();

        if (livros.contains(novoLivro)) {
            throw new LivroDuplicadoException(
                    novoLivro.getTitulo(),
                    novoLivro.getAutor(),
                    novoLivro.getAnoPublicacao()
            );
        }

        List<Livro> livrosAtualizados = new ArrayList<>(livros);

        livrosAtualizados.add(novoLivro);

        salvarAlteracoes(
                livrosAtualizados,
                estadoAtual.getUsuarios(),
                estadoAtual.getEmprestimos()
        );
    }

    public void cadastrarUsuario(String nome, String email)
            throws UsuarioDuplicadoException, IOException {

        Usuario novoUsuario = new Usuario(nome, email);

        List<Usuario> usuarios = estadoAtual.getUsuarios();

        if (usuarios.contains(novoUsuario)) {
            throw new UsuarioDuplicadoException(novoUsuario.getEmail());
        }

        List<Usuario> usuariosAtualizados = new ArrayList<>(usuarios);

        usuariosAtualizados.add(novoUsuario);

        salvarAlteracoes(
                estadoAtual.getLivros(),
                usuariosAtualizados,
                estadoAtual.getEmprestimos()
        );
    }

    public List<Livro> listarLivros() {
        return estadoAtual.getLivros();
    }

    public List<Usuario> listarUsuarios() {
        return estadoAtual.getUsuarios();
    }

    public List<Livro> buscarLivrosPorTitulo(String titulo) {
        String tituloPesquisado =
                NormalizadorTexto.normalizarParaPesquisa(titulo);

        if (tituloPesquisado.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um título para realizar a pesquisa."
            );
        }

        return estadoAtual.getLivros()
                .stream()
                .filter(livro -> NormalizadorTexto.normalizarParaPesquisa(
                        livro.getTitulo()
                ).contains(tituloPesquisado))
                .toList();
    }

    public List<Livro> buscarLivrosPorAutor(String autor) {
        String autorPesquisado =
                NormalizadorTexto.normalizarParaPesquisa(autor);

        if (autorPesquisado.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um autor para realizar a pesquisa."
            );
        }

        return estadoAtual.getLivros()
                .stream()
                .filter(livro -> NormalizadorTexto.normalizarParaPesquisa(
                        livro.getAutor()
                ).contains(autorPesquisado))
                .toList();
    }

    public Optional<Usuario> buscarUsuarioPorEmail(String email) {
        String emailPesquisado = Validador.validarEmail(email);

        return estadoAtual.getUsuarios()
                .stream()
                .map(usuario -> Map.entry(usuario.getEmail(), usuario))
                .filter(entrada -> entrada.getKey().equals(emailPesquisado))
                .map(Map.Entry::getValue)
                .findFirst();
    }

    public List<Livro> ordenarLivrosPorTitulo() {
        return estadoAtual.getLivros()
                .stream()
                .sorted()
                .toList();
    }

    public List<Livro> ordenarLivrosPorAno() {
        return estadoAtual.getLivros()
                .stream()
                .sorted(Comparator.comparingInt((Livro livro) -> livro.getAnoPublicacao())
                        .thenComparing(Comparator.naturalOrder()))
                .toList();
    }

    public Map<String, List<Livro>> agruparLivrosPorAutor() {
        Map<String, List<Livro>> gruposNormalizados = estadoAtual.getLivros()
                .stream()
                .collect(Collectors.groupingBy(
                        livro -> NormalizadorTexto.normalizarParaComparacao(
                                livro.getAutor()
                        ),
                        LinkedHashMap::new,
                        Collectors.toUnmodifiableList()
                ));

        Map<String, List<Livro>> livrosPorAutor = new LinkedHashMap<>();

        for (List<Livro> livros : gruposNormalizados.values()) {
            String nomeAutor = livros.getFirst().getAutor();

            livrosPorAutor.put(nomeAutor, livros);
        }

        return Collections.unmodifiableMap(livrosPorAutor);
    }

    public boolean livroEstaDisponivel(Livro livro)
            throws LivroNaoEncontradoException {

        Livro livroCadastrado = buscarLivroCadastrado(livro);

        return estadoAtual.getEmprestimos()
                .stream()
                .filter(Emprestimo::estaAtivo)
                .noneMatch(emprestimo ->
                        emprestimo.getLivro().equals(livroCadastrado));
    }

    public void emprestarLivro(Livro livro, String email)
            throws LivroNaoEncontradoException,
            UsuarioNaoEncontradoException,
            LivroIndisponivelException,
            IOException {

        Livro livroCadastrado = buscarLivroCadastrado(livro);

        Usuario usuario = buscarUsuarioPorEmail(email)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(email));

        if (!livroEstaDisponivel(livroCadastrado)) {
            throw new LivroIndisponivelException(
                    livroCadastrado.getTitulo()
            );
        }

        Emprestimo novoEmprestimo = new Emprestimo(
                livroCadastrado,
                usuario
        );

        List<Emprestimo> emprestimosAtualizados =
                new ArrayList<>(estadoAtual.getEmprestimos());

        emprestimosAtualizados.add(novoEmprestimo);

        salvarAlteracoes(
                estadoAtual.getLivros(),
                estadoAtual.getUsuarios(),
                emprestimosAtualizados
        );
    }

    public void devolverLivro(Livro livro)
        throws LivroNaoEncontradoException,
        LivroNaoEmprestadoException,
        IOException {

        Livro livroCadastrado = buscarLivroCadastrado(livro);

        List<Emprestimo> emprestimosAtualizados =
                new ArrayList<>(estadoAtual.getEmprestimos());

        for (int indice = 0; indice < emprestimosAtualizados.size(); indice++) {

            Emprestimo emprestimo = emprestimosAtualizados.get(indice);

            if (emprestimo.estaAtivo()
                    && emprestimo.getLivro().equals(livroCadastrado)) {

                Emprestimo emprestimoDevolvido = emprestimo.copiar();

                emprestimoDevolvido.registrarDevolucao();

                emprestimosAtualizados.set(indice, emprestimoDevolvido);

                salvarAlteracoes(
                        estadoAtual.getLivros(),
                        estadoAtual.getUsuarios(),
                        emprestimosAtualizados
                );

                return;
            }
        }

        throw new LivroNaoEmprestadoException(
                livroCadastrado.getTitulo()
        );
    }

    public List<Livro> listarLivrosDisponiveis() {
        Set<Livro> livrosEmprestados = new HashSet<>();

        for (Emprestimo emprestimo : estadoAtual.getEmprestimos()) {
            if (emprestimo.estaAtivo()) {
                livrosEmprestados.add(emprestimo.getLivro());
            }
        }

        return estadoAtual.getLivros()
                .stream()
                .filter(livro -> !livrosEmprestados.contains(livro))
                .toList();
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        return estadoAtual.getEmprestimos()
                .stream()
                .filter(Emprestimo::estaAtivo)
                .map(Emprestimo::copiar)
                .toList();
    }

    public List<Emprestimo> listarHistoricoEmprestimos() {
        return estadoAtual.getEmprestimos()
                .stream()
                .sorted(Comparator.comparing(
                        Emprestimo::getDataHoraEmprestimo
                ).reversed())
                .map(Emprestimo::copiar)
                .toList();
    }

    private Livro buscarLivroCadastrado(Livro livro)
            throws LivroNaoEncontradoException {

        if (livro == null) {
            throw new IllegalArgumentException(
                    "O livro informado não pode ser nulo."
            );
        }

        return  estadoAtual.getLivros()
                .stream()
                .filter(livro::equals)
                .findFirst()
                .orElseThrow(() -> new LivroNaoEncontradoException(livro.getTitulo()));
    }

    private void salvarAlteracoes(List<Livro> livros,
                                  List<Usuario> usuarios,
                                  List<Emprestimo> emprestimos)
            throws IOException {

        DadosBiblioteca novoEstado = new DadosBiblioteca(livros,
                usuarios,
                emprestimos
        );

        persistencia.salvar(novoEstado);

        estadoAtual = novoEstado;
    }
}
