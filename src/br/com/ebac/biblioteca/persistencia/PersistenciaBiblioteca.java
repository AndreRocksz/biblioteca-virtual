package br.com.ebac.biblioteca.persistencia;

import java.io.IOException;
import java.io.InputStream;
import java.io.InvalidObjectException;
import java.io.ObjectInputFilter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.nio.file.AtomicMoveNotSupportedException;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.Objects;
import java.util.Optional;

public final class PersistenciaBiblioteca {

    private static final ObjectInputFilter FILTRO_DESSERIALIZACAO =
            ObjectInputFilter.Config.createFilter(
                    "maxdepth=20;"
                            + "maxrefs=100000;"
                            + "maxarray=100000;"
                            + "maxbytes=52428800;"
                            + "br.com.ebac.biblioteca.persistencia.DadosBiblioteca;"
                            + "br.com.ebac.biblioteca.modelo.Livro;"
                            + "br.com.ebac.biblioteca.modelo.Usuario;"
                            + "br.com.ebac.biblioteca.modelo.Emprestimo;"
                            + "java.util.ArrayList;"
                            + "java.lang.Object;"
                            + "java.time.Ser;"
                            + "java.time.LocalDateTime;"
                            + "!*"
            );

    private final Path caminhoArquivo;

    public PersistenciaBiblioteca(Path caminhoArquivo) {
        this.caminhoArquivo = Objects.requireNonNull(
                caminhoArquivo,
                "O caminho do arquivo é obrigatório."
        ).toAbsolutePath().normalize();

        if (this.caminhoArquivo.getFileName() == null) {
            throw new IllegalArgumentException(
                    "O caminho deve identificar um arquivo."
            );
        }
    }

    public void salvar(DadosBiblioteca dadosBiblioteca) throws IOException {
        Objects.requireNonNull(
                dadosBiblioteca,
                "Os dados da biblioteca são obrigatórios."
        );

        Path diretorio = caminhoArquivo.getParent();

        Files.createDirectories(diretorio);

        Path arquivoTemporario = Files.createTempFile(
                diretorio,
                "biblioteca-",
                ".tmp"
        );

        try {
            gravarArquivoTemporario(arquivoTemporario, dadosBiblioteca);
            validarArquivoTemporario(arquivoTemporario);
            substituirArquivo(arquivoTemporario);
        } catch (IOException | RuntimeException excecao) {
            try {
                Files.deleteIfExists(arquivoTemporario);
            } catch (IOException falhaLimpeza) {
                excecao.addSuppressed(falhaLimpeza);
            }

            throw excecao;
        }
    }

    public Optional<DadosBiblioteca> carregar()
            throws IOException, ClassNotFoundException {

        if (Files.notExists(caminhoArquivo, LinkOption.NOFOLLOW_LINKS)) {
            return Optional.empty();
        }

        return Optional.of(lerArquivo(caminhoArquivo));
    }

    private DadosBiblioteca lerArquivo(Path arquivo)
            throws IOException, ClassNotFoundException {

        try (InputStream fluxoArquivo = Files.newInputStream(arquivo);
             ObjectInputStream entrada = new ObjectInputStream(fluxoArquivo)) {

            entrada.setObjectInputFilter(FILTRO_DESSERIALIZACAO);

            Object objetoRecuperado = entrada.readObject();

            if (!(objetoRecuperado instanceof DadosBiblioteca dadosBiblioteca)) {
                throw new InvalidObjectException(
                        "O arquivo não contém dados válidos da biblioteca."
                );
            }

            return dadosBiblioteca;
        }
    }

    private void gravarArquivoTemporario(
            Path arquivoTemporario,
            DadosBiblioteca dadosBiblioteca
    ) throws IOException {

        try (OutputStream fluxoArquivo = Files.newOutputStream(arquivoTemporario);
             ObjectOutputStream saida = new ObjectOutputStream(fluxoArquivo)) {

            saida.writeObject(dadosBiblioteca);
        }
    }

    private void validarArquivoTemporario(Path arquivoTemporario)
            throws IOException {

        try {
            lerArquivo(arquivoTemporario);
        } catch (ClassNotFoundException excecao) {
            throw new IOException(
                    "Não foi possível validar os dados antes do salvamento.",
                    excecao
            );
        }
    }

    private void substituirArquivo(Path arquivoTemporario) throws IOException {
        try {
            Files.move(
                    arquivoTemporario,
                    caminhoArquivo,
                    StandardCopyOption.ATOMIC_MOVE,
                    StandardCopyOption.REPLACE_EXISTING
            );
        } catch (AtomicMoveNotSupportedException excecao) {
            Files.move(
                    arquivoTemporario,
                    caminhoArquivo,
                    StandardCopyOption.REPLACE_EXISTING
            );
        }
    }
}