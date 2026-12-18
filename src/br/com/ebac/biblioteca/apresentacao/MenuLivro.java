package br.com.ebac.biblioteca.apresentacao;

import br.com.ebac.biblioteca.excecao.LivroDuplicadoException;
import br.com.ebac.biblioteca.modelo.Livro;
import br.com.ebac.biblioteca.servico.Biblioteca;
import br.com.ebac.biblioteca.util.Validador;

import java.io.IOException;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Set;

public final class MenuLivro {

    private final Biblioteca biblioteca;
    private final EntradaConsole entradaConsole;


    public MenuLivro(Biblioteca biblioteca,
                     EntradaConsole entradaConsole) {

        this.biblioteca = Objects.requireNonNull(biblioteca,
                "A biblioteca é obrigatória");

        this.entradaConsole = Objects.requireNonNull(
                entradaConsole,
                "A entrada do console é obrigatória."
        );
    }

    public void executar() {
        while (true) {
            exibirMenu();

            int opcao = entradaConsole.lerOpcao(0, 8);

            try {
                switch (opcao) {
                    case 1 -> cadastrarLivro();
                    case 2 -> exibirLivros(biblioteca.listarLivros());
                    case 3 -> buscarPorTitulo();
                    case 4 -> buscarPorAutor();
                    case 5 -> exibirLivros(biblioteca.ordenarLivrosPorTitulo());
                    case 6 -> exibirLivros(biblioteca.ordenarLivrosPorAno());
                    case 7 -> agruparPorAutor();
                    case 8 -> exibirLivros(biblioteca.listarLivrosDisponiveis());

                    case 0 -> {
                        return;
                    }
                }
            } catch (LivroDuplicadoException | IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());

            } catch (IOException e) {
                entradaConsole.exibirErro(
                        "Não foi possível salvar o cadastro do livro. "
                                + "Verifique o acesso ao arquivo de dados."

                );
            }

            entradaConsole.aguardarEnter();
        }
    }

    private void exibirMenu() {
        System.out.println("""

                ========================================
                           GESTÃO DE LIVROS
                ========================================

                1 - Cadastrar livro
                2 - Listar todos os livros
                3 - Buscar livros por título
                4 - Buscar livros por autor
                5 - Ordenar livros por título
                6 - Ordenar livros por ano de publicação
                7 - Agrupar livros por autor
                8 - Listar livros disponíveis

                0 - Voltar ao menu principal

                ========================================
                """);
    }

    private void cadastrarLivro()
            throws LivroDuplicadoException, IOException {

        System.out.println("\n========== CADASTRO DE LIVRO ==========");

        entradaConsole.exibirInformacao(
                "Digite /cancelar para interromper o cadastro."
        );

        Optional<String> titulo = entradaConsole.lerTexto("Título: ");

        if (titulo.isEmpty()) {
            informarCancelamento();
            return;
        }

        Optional<String> autor = entradaConsole.lerTexto("Autor: ");

        if (autor.isEmpty()) {
            informarCancelamento();
            return;
        }

        OptionalInt anoPublicacao = lerAnoPublicacao();

        if (anoPublicacao.isEmpty()) {
            informarCancelamento();
            return;
        }

        biblioteca.cadastrarLivro(
                titulo.get(),
                autor.get(),
                anoPublicacao.getAsInt()
        );

        entradaConsole.exibirSucesso(
                "Livro cadastrado com sucesso!"
        );
    }

    private OptionalInt lerAnoPublicacao() {
        while (true) {
            OptionalInt ano = entradaConsole.lerInteiro(
                    "Ano de publicação: "
            );

            if (ano.isEmpty()) {
                return OptionalInt.empty();
            }

            try {
                int anoValidado = Validador.validarAnoPublicacao(
                        ano.getAsInt()
                );

                return OptionalInt.of(anoValidado);

            } catch (IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());
            }
        }
    }

    private void buscarPorTitulo() {
        System.out.println("\n========== BUSCA POR TÍTULO ==========");

        Optional<String> titulo = entradaConsole.lerTexto(
                "Informe o título ou /cancelar: "
        );

        if (titulo.isEmpty()) {
            informarCancelamento();
            return;
        }

        List<Livro> livros = biblioteca.buscarLivrosPorTitulo(
                titulo.get()
        );

        exibirLivros(livros);
    }

    private void buscarPorAutor() {
        System.out.println("\n========== BUSCA POR AUTOR ==========");

        Optional<String> autor = entradaConsole.lerTexto(
                "Informe o autor ou /cancelar: "
        );

        if (autor.isEmpty()) {
            informarCancelamento();
            return;
        }

        List<Livro> livros = biblioteca.buscarLivrosPorAutor(
                autor.get()
        );

        exibirLivros(livros);
    }

    private void agruparPorAutor() {
        Map<String, List<Livro>> livrosPorAutor =
                biblioteca.agruparLivrosPorAutor();

        if (livrosPorAutor.isEmpty()) {
            entradaConsole.exibirInformacao(
                    "Nenhum Livro cadastrado"
            );
            return;
        }

        Set<Livro> livrosDisponiveis = new HashSet<>(
                biblioteca.listarLivrosDisponiveis()
        );

        System.out.println("\n========== LIVROS POR AUTOR ==========");

        for (Map.Entry<String, List<Livro>> grupo : livrosPorAutor.entrySet()) {

            System.out.println("\nAutor: " + grupo.getKey());

            exibirLista(grupo.getValue(), livrosDisponiveis);
        }

        System.out.println(
                "\nTotal de autores: " +  livrosPorAutor.size()
        );
    }

    private void exibirLivros(List<Livro> livros) {
        if (livros.isEmpty()) {
            entradaConsole.exibirInformacao(
                    "Nenhum livro encontrado."
            );
            return;
        }

        Set<Livro> livrosDisponiveis = new HashSet<>(
                biblioteca.listarLivrosDisponiveis()
        );

        System.out.println("\n========== LIVROS ==========");

        exibirLista(livros, livrosDisponiveis);

        System.out.println("\nTotal de livros: " +  livros.size());
    }

    private void exibirLista(List<Livro> livros, Set<Livro> livrosDisponiveis) {

        for (int indice = 0; indice < livros.size(); indice++) {
            Livro livro = livros.get(indice);

            String situacao = livrosDisponiveis.contains(livro)
                    ? "Disponível"
                    : "Emprestado";

            System.out.printf(
                    "%n%d. %s%n   Autor: %s%n   Ano: %d%n   Situação: %s%n",
                    indice + 1,
                    livro.getTitulo(),
                    livro.getAutor(),
                    livro.getAnoPublicacao(),
                    situacao
            );
        }
    }

    private void informarCancelamento() {
        entradaConsole.exibirInformacao("Operação cancelada.");
    }
}
