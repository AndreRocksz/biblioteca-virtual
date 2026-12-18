package br.com.ebac.biblioteca.apresentacao;

import br.com.ebac.biblioteca.excecao.BibliotecaException;
import br.com.ebac.biblioteca.modelo.Emprestimo;
import br.com.ebac.biblioteca.modelo.Livro;
import br.com.ebac.biblioteca.servico.Biblioteca;
import br.com.ebac.biblioteca.util.Validador;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;

public final class MenuEmprestimo {

    private static final DateTimeFormatter FORMATO_DATA_HORA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private final Biblioteca biblioteca;
    private final EntradaConsole entradaConsole;

    public MenuEmprestimo(Biblioteca biblioteca, EntradaConsole entradaConsole) {
        this.biblioteca = Objects.requireNonNull(
                biblioteca, "A biblioteca é obrigatória."
        );

        this.entradaConsole = Objects.requireNonNull(
                entradaConsole, "A entrada do console é obrigatória."
        );
    }

    public void executar() {
        while (true) {
            System.out.println("""

                    ========== EMPRÉSTIMOS E DEVOLUÇÕES ==========
                    1 - Emprestar livro
                    2 - Devolver livro
                    3 - Listar empréstimos ativos
                    4 - Consultar histórico de empréstimos
                    0 - Voltar ao menu principal
                    """);

            int opcao = entradaConsole.lerOpcao(0, 4);

            try {
                switch (opcao) {
                    case 1 -> emprestarLivro();
                    case 2 -> devolverLivro();

                    case 3 -> exibirEmprestimos(
                            "EMPRÉSTIMOS ATIVOS",
                            biblioteca.listarEmprestimosAtivos()
                    );

                    case 4 -> exibirEmprestimos(
                            "HISTÓRICO",
                            biblioteca.listarHistoricoEmprestimos()
                    );

                    case 0 -> {
                        return;
                    }
                }

            } catch (BibliotecaException | IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());

            } catch (IOException e) {
                entradaConsole.exibirErro(
                        "Não foi possível salvar a operação. Verifique o arquivo de dados."
                );
            }

            entradaConsole.aguardarEnter();
        }
    }

    private void emprestarLivro() throws BibliotecaException, IOException {
        Optional<Livro> livro = selecionarLivro();

        if (livro.isEmpty()) {
            return;
        }

        Optional<String> email = lerEmail();

        if (email.isEmpty()) {
            informarCancelamento();
            return;
        }

        biblioteca.emprestarLivro(livro.get(), email.get());

        entradaConsole.exibirSucesso(
                "Empréstimo registrado com sucesso."
        );
    }

    private void devolverLivro() throws BibliotecaException, IOException {
        Optional<Livro> livro = selecionarLivro();

        if (livro.isEmpty()) {
            return;
        }

        biblioteca.devolverLivro(livro.get());

        entradaConsole.exibirSucesso(
                "Devolução registrada com sucesso."
        );
    }

    private Optional<Livro> selecionarLivro() {
        entradaConsole.exibirInformacao(
                "Digite /cancelar em qualquer campo para voltar."
        );

        Optional<String> titulo = entradaConsole.lerTexto(
                "Título ou parte do título: "
        );

        if (titulo.isEmpty()) {
            informarCancelamento();
            return Optional.empty();
        }

        List<Livro> livros = biblioteca.buscarLivrosPorTitulo(titulo.get());

        if (livros.isEmpty()) {
            entradaConsole.exibirInformacao("Nenhum livro encontrado.");
            return Optional.empty();
        }

        for (int indice = 0; indice < livros.size(); indice++) {
            Livro livro = livros.get(indice);

            System.out.printf(
                    "%d. %s — %s (%d)%n",
                    indice + 1,
                    livro.getTitulo(),
                    livro.getAutor(),
                    livro.getAnoPublicacao()
            );
        }

        while (true) {
            OptionalInt escolha = entradaConsole.lerInteiro(
                    "Número do livro: "
            );

            if (escolha.isEmpty()) {
                informarCancelamento();
                return Optional.empty();
            }

            int numero = escolha.getAsInt();

            if (numero >= 1 && numero <= livros.size()) {
                return Optional.of(livros.get(numero - 1));
            }

            entradaConsole.exibirErro(
                    "Escolha um número entre 1 e " + livros.size() + "."
            );
        }
    }

    private Optional<String> lerEmail() {
        while (true) {
            Optional<String> email = entradaConsole.lerTexto(
                    "E-mail do usuário: "
            );

            if (email.isEmpty()) {
                return Optional.empty();
            }

            try {
                return Optional.of(Validador.validarEmail(email.get()));

            } catch (IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());
            }
        }
    }

    private void exibirEmprestimos(String titulo,
                                   List<Emprestimo> emprestimos) {

        System.out.println("\n========== " + titulo + " ==========");

        if (emprestimos.isEmpty()) {
            entradaConsole.exibirInformacao(
                    "Nenhum empréstimo nesta consulta."
            );
            return;
        }

        for (Emprestimo emprestimo : emprestimos) {
            Livro livro = emprestimo.getLivro();

            String devolucao = emprestimo.estaAtivo()
                    ? "Pendente"
                    : emprestimo.getDataHoraDevolucao().format(FORMATO_DATA_HORA);

            System.out.printf(
                    "%nLivro: %s — %s (%d)%n",
                    livro.getTitulo(),
                    livro.getAutor(),
                    livro.getAnoPublicacao()
            );

            System.out.printf(
                    "Usuário: %s (%s)%n",
                    emprestimo.getUsuario().getNome(),
                    emprestimo.getUsuario().getEmail()
            );

            System.out.println(
                    "Empréstimo: "
                            + emprestimo.getDataHoraEmprestimo().format(FORMATO_DATA_HORA)
            );

            System.out.println("Devolução: " + devolucao);
        }

        System.out.println("\nTotal de empréstimos: " + emprestimos.size());
    }

    private void informarCancelamento() {
        entradaConsole.exibirInformacao("Operação cancelada.");
    }
}