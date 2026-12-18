package br.com.ebac.biblioteca.modelo;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

public final class Emprestimo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    private final Livro livro;
    private final Usuario usuario;
    private final LocalDateTime dataHoraEmprestimo;
    private LocalDateTime dataHoraDevolucao;

    public Emprestimo(Livro livro, Usuario usuario) {

        if (livro == null) {
            throw new IllegalArgumentException(
                    "O livro do empréstimo é obrigatório."
            );
        }

        if (usuario == null) {
            throw new IllegalArgumentException(
                    "O usuário do empréstimo é obrigatório."
            );
        }

        this.livro = livro;
        this.usuario = usuario;
        this.dataHoraEmprestimo = LocalDateTime.now();
        this.dataHoraDevolucao = null;
    }

    private Emprestimo (Emprestimo original) {
        this.livro = original.livro;
        this.usuario = original.usuario;
        this.dataHoraEmprestimo = original.dataHoraEmprestimo;
        this.dataHoraDevolucao = original.dataHoraDevolucao;
    }

    public Emprestimo copiar() {
        return new Emprestimo(this);
    }

    public Livro getLivro() {
        return livro;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getDataHoraEmprestimo() {
        return dataHoraEmprestimo;
    }

    public LocalDateTime getDataHoraDevolucao() {
        return dataHoraDevolucao;
    }

    public boolean estaAtivo() {
        return dataHoraDevolucao == null;
    }

    public void registrarDevolucao() {
        if (!estaAtivo()) {
            throw new IllegalStateException(
                    "Este empréstimo já foi encerrado."
            );
        }

        LocalDateTime momentoDevolucao = LocalDateTime.now();

        if (momentoDevolucao.isBefore(dataHoraEmprestimo)) {
            throw new IllegalStateException(
                    "A data de devolução não pode ser anterior à data do empréstimo."
            );
        }

        this.dataHoraDevolucao = momentoDevolucao;
    }

    @Override
    public String toString() {
        return "Emprestimo{" +
                "livro=" + livro +
                ", usuario=" + usuario +
                ", dataHoraEmprestimo=" + dataHoraEmprestimo +
                ", dataHoraDevolucao=" + dataHoraDevolucao +
                '}';
    }
}
