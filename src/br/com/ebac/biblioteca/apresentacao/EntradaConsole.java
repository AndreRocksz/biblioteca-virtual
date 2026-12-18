package br.com.ebac.biblioteca.apresentacao;

import java.util.Objects;
import java.util.Optional;
import java.util.OptionalInt;
import java.util.Scanner;

public final class EntradaConsole {

    private static final String COMANDO_CANCELAR = "/cancelar";

    private final Scanner scanner;

    public EntradaConsole(Scanner scanner) {
        this.scanner = Objects.requireNonNull(
                scanner,
                "O leitor de entrada é obrigatório."
        );
    }

    public String lerLinha(String mensagem) {
        System.out.print(mensagem);

        return scanner.nextLine().strip();
    }

    public Optional<String> lerTexto(String mensagem) {
        while (true) {
            String texto = lerLinha(mensagem);

            if (texto.equalsIgnoreCase(COMANDO_CANCELAR)) {
                return Optional.empty();
            }

            if (texto.isBlank()) {
                exibirErro("Este campo é obrigatório.");
                continue;
            }

            return Optional.of(texto);
        }
    }

    public OptionalInt lerInteiro(String mensagem) {
        while (true) {
            Optional<String> entrada = lerTexto(mensagem);

            if (entrada.isEmpty()) {
                return OptionalInt.empty();
            }

            try {
                int numero = Integer.parseInt(entrada.get());

                return OptionalInt.of(numero);
            } catch (NumberFormatException e) {
                exibirErro("Digite um número inteiro válido.");
            }
        }
    }

    public int lerOpcao(int minimo, int maximo) {
        if (minimo > maximo) {
            throw new IllegalArgumentException(
                    "O intervalo de opções é inválido."
            );
        }

        while (true) {
            String entrada = lerLinha("Escolha uma opção: ");

            try {
                int opcao = Integer.parseInt(entrada);

                if (opcao >= minimo && opcao <= maximo) {
                    return opcao;
                }

                exibirErro(
                        "Escolha uma opção entre "
                                + minimo + " e " + maximo + "."
                );

            } catch (NumberFormatException e) {
                exibirErro("Digite uma opção numérica válida.");
            }
        }
    }

    public void exibirSucesso(String mensagem) {
        System.out.println("[SUCESSO] " + mensagem);
    }

    public void exibirErro(String mensagem) {
        System.out.println("[ERRO] " + mensagem);
    }

    public void exibirInformacao(String mensagem) {
        System.out.println("[INFO] " + mensagem);
    }

    public void aguardarEnter() {
        lerLinha("\nPressione ENTER para continuar...");
    }
}
