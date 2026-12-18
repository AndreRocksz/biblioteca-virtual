package br.com.ebac.biblioteca.apresentacao;

import br.com.ebac.biblioteca.excecao.UsuarioDuplicadoException;
import br.com.ebac.biblioteca.modelo.Usuario;
import br.com.ebac.biblioteca.servico.Biblioteca;
import br.com.ebac.biblioteca.util.Validador;

import java.io.IOException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public final class MenuUsuario {

    private final Biblioteca biblioteca;
    private final EntradaConsole entradaConsole;


    public MenuUsuario(Biblioteca biblioteca, EntradaConsole entradaConsole) {

        this.biblioteca = Objects.requireNonNull(
                biblioteca,
                "A biblioteca é obrigatória."
        );

        this.entradaConsole = Objects.requireNonNull(
                entradaConsole,
                "A entrada do console é obrigatória."
        );
    }

    public void executar() {
        while (true) {
            exibirMenu();

            int opcao = entradaConsole.lerOpcao(0, 3);

            try {
                switch (opcao) {
                    case 1 -> cadastrarUsuario();
                    case 2 -> listarUsuarios();
                    case 3 -> buscarPorEmail();

                    case 0 -> {
                        return;
                    }
                }

            } catch (UsuarioDuplicadoException | IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());

            } catch (IOException e) {
                entradaConsole.exibirErro(
                        "Não foi possível salvar o cadastro do usuário. "
                                + "Verifique o acesso ao arquivo de dados."
                );
            }

            entradaConsole.aguardarEnter();
        }
    }

    private void exibirMenu() {
        System.out.println("""

                ========================================
                          GESTÃO DE USUÁRIOS
                ========================================

                1 - Cadastrar usuário
                2 - Listar todos os usuários
                3 - Buscar usuário por e-mail

                0 - Voltar ao menu principal

                ========================================
                """);
    }

    private void cadastrarUsuario()
            throws UsuarioDuplicadoException, IOException {

        System.out.println("\n========== CADASTRO DE USUÁRIO ==========");

        entradaConsole.exibirInformacao(
                "Digite /cancelar para interromper o cadastro."
        );

        Optional<String> nome = lerNome();

        if (nome.isEmpty()) {
            informarCancelamento();
            return;
        }

        Optional<String> email = lerEmail();

        if (email.isEmpty()) {
            informarCancelamento();
            return;
        }

        biblioteca.cadastrarUsuario(
                nome.get(),
                email.get()
        );

        entradaConsole.exibirSucesso(
                "Usuário cadastrado com sucesso."
        );
    }

    private Optional<String> lerNome() {
        while (true) {
            Optional<String> nome = entradaConsole.lerTexto("Nome: ");

            if (nome.isEmpty()) {
                return Optional.empty();
            }

            try {
                String nomeValidado = Validador.validarNome(nome.get());

                return Optional.of(nomeValidado);

            } catch (IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());
            }
        }
    }

    private Optional<String> lerEmail() {
        while (true) {
            Optional<String> email = entradaConsole.lerTexto("E-mail: ");

            if (email.isEmpty()) {
                return Optional.empty();
            }

            try {
                String emailValidado = Validador.validarEmail(email.get());

                return Optional.of(emailValidado);

            } catch (IllegalArgumentException e) {
                entradaConsole.exibirErro(e.getMessage());
            }
        }
    }

    private void listarUsuarios() {
        List<Usuario> usuarios = biblioteca.listarUsuarios();

        if (usuarios.isEmpty()) {
            entradaConsole.exibirInformacao(
                    "Nenhum usuário cadastrado."
            );
            return;
        }

        System.out.println("\n========== USUÁRIOS CADASTRADOS ==========");

        for (int indice = 0; indice < usuarios.size(); indice++) {
            Usuario usuario = usuarios.get(indice);

            System.out.printf(
                    "%n%d. %s%n   E-mail: %s%n",
                    indice + 1,
                    usuario.getNome(),
                    usuario.getEmail()
            );
        }

        System.out.println("\nTotal de usuários: " +  usuarios.size());
    }

    private void buscarPorEmail() {
        System.out.println("\n========== BUSCA POR E-MAIL ==========");

        entradaConsole.exibirInformacao(
                "Digite /cancelar para interromper a busca."
        );

        Optional<String> email = lerEmail();

        if (email.isEmpty()) {
            informarCancelamento();
            return;
        }

        Optional<Usuario> usuarioEncontrado =
                biblioteca.buscarUsuarioPorEmail(email.get());

        if (usuarioEncontrado.isEmpty()) {
            entradaConsole.exibirInformacao(
                    "Nenhum usuário encontrado com o e-mail informado."
            );
            return;
        }

        Usuario usuario = usuarioEncontrado.get();

        System.out.printf(
                "%nNome: %s%nE-mail: %s%n",
                usuario.getNome(),
                usuario.getEmail()
        );
    }

    private void informarCancelamento() {
        entradaConsole.exibirInformacao("Operação cancelada.");
    }
}
