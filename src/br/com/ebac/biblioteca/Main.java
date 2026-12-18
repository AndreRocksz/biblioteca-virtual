package br.com.ebac.biblioteca;


import br.com.ebac.biblioteca.apresentacao.EntradaConsole;
import br.com.ebac.biblioteca.apresentacao.MenuPrincipal;
import br.com.ebac.biblioteca.inicializacao.AcervoInicial;
import br.com.ebac.biblioteca.persistencia.DadosBiblioteca;
import br.com.ebac.biblioteca.persistencia.PersistenciaBiblioteca;
import br.com.ebac.biblioteca.servico.Biblioteca;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

public final class Main {

    private static final Path ARQUIVO_DADOS =
            Path.of("dados", "biblioteca.dat");

    private Main() {

    }

    public static void main(final String[] args) {
        Scanner scanner = new Scanner(System.in);
        EntradaConsole entradaConsole = new EntradaConsole(scanner);

        try {
            PersistenciaBiblioteca persistencia =
                    new PersistenciaBiblioteca(ARQUIVO_DADOS);

            DadosBiblioteca dadosIniciais =
                    carregarOuCriarDados(persistencia);

            Biblioteca biblioteca =
                    new Biblioteca(persistencia, dadosIniciais);

            MenuPrincipal menuPrincipal =
                    new MenuPrincipal(biblioteca, entradaConsole);

            menuPrincipal.executar();

        } catch (IOException e) {
            entradaConsole.exibirErro(
                    "Não foi possível abrir ou criar a biblioteca. Verifique o arquivo "
                    + ARQUIVO_DADOS.toAbsolutePath()
                    + " e as permissões de acesso."
            );

        } catch (ClassNotFoundException e) {
            entradaConsole.exibirErro(
                    "Falta uma classe necessária para ler os dados salvos da biblioteca."
            );

        } catch (NoSuchElementException e) {
            entradaConsole.exibirInformacao(
                    "Entrada do console encerrada."
            );

        } finally {
            scanner.close();
        }
    }

    private static DadosBiblioteca carregarOuCriarDados(
            PersistenciaBiblioteca persistencia)
            throws IOException, ClassNotFoundException {

        Optional<DadosBiblioteca> dadosSalvos = persistencia.carregar();

        if (dadosSalvos.isPresent()) {
            return dadosSalvos.get();
        }

        DadosBiblioteca dadosIniciais = new DadosBiblioteca(
                AcervoInicial.criarLivros(),
                List.of(),
                List.of()
        );

        persistencia.salvar(dadosIniciais);

        return dadosIniciais;
    }
}
