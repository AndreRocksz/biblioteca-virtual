package br.com.ebac.biblioteca.apresentacao;

import br.com.ebac.biblioteca.servico.Biblioteca;

import java.util.Objects;

public final class MenuPrincipal {

    private final EntradaConsole entradaConsole;
    private final MenuLivro menuLivro;
    private final MenuUsuario menuUsuario;
    private final MenuEmprestimo menuEmprestimo;

    public MenuPrincipal(Biblioteca biblioteca, EntradaConsole entradaConsole) {
        Objects.requireNonNull(biblioteca, "A biblioteca é obrigatória.");

        this.entradaConsole = Objects.requireNonNull(
                entradaConsole, "A entrada do console é obrigatória."
        );

        this.menuLivro = new MenuLivro(biblioteca, entradaConsole);
        this.menuUsuario = new MenuUsuario(biblioteca, entradaConsole);
        this.menuEmprestimo = new MenuEmprestimo(biblioteca, entradaConsole);
    }

    public void executar() {
        while (true) {
            exibirMenu();

            switch (entradaConsole.lerOpcao(0, 3)) {
                case 1 -> menuLivro.executar();
                case 2 -> menuUsuario.executar();
                case 3 -> menuEmprestimo.executar();

                case 0 -> {
                    entradaConsole.exibirInformacao("Sistema encerrado.");
                    return;
                }
            }
        }
    }

    private void exibirMenu() {
        System.out.println("""

                ========================================
                         BIBLIOTECA DIGITAL
                ========================================
                1 - Gestão de livros
                2 - Gestão de usuários
                3 - Empréstimos e devoluções
                0 - Sair
                ========================================
                """);
    }
}
