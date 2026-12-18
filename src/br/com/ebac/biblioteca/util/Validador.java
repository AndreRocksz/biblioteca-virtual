package br.com.ebac.biblioteca.util;

import java.time.Year;
import java.util.regex.Pattern;

public final class Validador {

    private static final int TAMANHO_MINIMO_NOME = 2;
    private static final int TAMANHO_MAXIMO_NOME = 100;
    private static final int TAMANHO_MAXIMO_EMAIL = 254;
    private static final int TAMANHO_MAXIMO_PARTE_LOCAL = 64;
    private static final int ANO_MINIMO_PUBLICACAO = 1;

    private static final Pattern PADRAO_NOME = Pattern.compile(
            "\\p{L}[\\p{L}\\p{M}]*+(?:[ '\\-’]\\p{L}[\\p{L}\\p{M}]*+)*+"
    );

    private static final Pattern PADRAO_EMAIL = Pattern.compile(
            "[a-z0-9_+\\-]+(?:\\.[a-z0-9_+\\-]+)*"
                        + "@"
                        + "(?:[a-z0-9](?:[a-z0-9\\-]{0,61}[a-z0-9])?\\.)+"
                        + "[a-z]{2,63}"
    );

    private static final Pattern ESPACOS_EMAIL = Pattern.compile(
            "\\s", Pattern.UNICODE_CHARACTER_CLASS
    );

    private Validador() {
    }

    public static String validarNome(String nome) {
        String nomeNormalizado = validarTextoObrigatorio(nome, "Nome");

        int tamanhoNome = nomeNormalizado.codePointCount(
                0, nomeNormalizado.length()
        );

        if (tamanhoNome < TAMANHO_MINIMO_NOME || tamanhoNome > TAMANHO_MAXIMO_NOME) {
            throw new IllegalArgumentException(
                    "O nome deve possuir entre " + TAMANHO_MINIMO_NOME
                            + " e " + TAMANHO_MAXIMO_NOME + " caracteres."
            );
        }

        if (!PADRAO_NOME.matcher(nomeNormalizado).matches()) {
            throw new IllegalArgumentException(
                    "Nome inválido. Utilize letras, espaços, hífens ou "
                            + "apóstrofos entre as partes do nome."
            );
        }

        return nomeNormalizado;
    }

    public static String validarEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException(
                    "O campo E-mail é obrigatório."
            );
        }

        String emailNormalizado = NormalizadorTexto.normalizarEmail(email);

        if (emailNormalizado.length() > TAMANHO_MAXIMO_EMAIL) {
            throw new IllegalArgumentException(
                    "O e-mail deve possuir no máximo " + TAMANHO_MAXIMO_EMAIL + " caracteres."
            );
        }

        if (ESPACOS_EMAIL.matcher(emailNormalizado).find()) {
            throw new IllegalArgumentException(
                    "O e-mail não pode conter espaços internos."
            );
        }

        int posicaoArroba = emailNormalizado.indexOf('@');

        if (posicaoArroba == -1 || posicaoArroba != emailNormalizado.lastIndexOf('@')) {
            throw new IllegalArgumentException(
                    "O e-mail deve conter exatamente um caractere '@'."
            );
        }

        if (posicaoArroba > TAMANHO_MAXIMO_PARTE_LOCAL) {
            throw new IllegalArgumentException(
                    "A parte anterior ao '@' deve possuir no máximo "
                    + TAMANHO_MAXIMO_PARTE_LOCAL + " caracteres."
            );
        }

        if (!PADRAO_EMAIL.matcher(emailNormalizado).matches()) {
            throw new IllegalArgumentException(
                    "Formato de e-mail inválido. Exemplo de e-mail válido: usuario@example.com"
            );
        }

        return emailNormalizado;
    }

    public static String validarTitulo(String titulo) {
        return validarTextoObrigatorio(titulo, "Título");
    }

     public static String validarAutor(String autor) {
        return validarTextoObrigatorio(autor, "Autor");
     }

     public static int validarAnoPublicacao(int anoPublicacao) {
        int anoAtual = Year.now().getValue();

        if (anoPublicacao < ANO_MINIMO_PUBLICACAO || anoPublicacao > anoAtual) {
            throw new IllegalArgumentException(
                    "O ano de publicação deve estar entre "
                            + ANO_MINIMO_PUBLICACAO + " e " + anoAtual + "."
            );
        }

        return anoPublicacao;
     }

     private static String validarTextoObrigatorio(String texto, String campo) {
        if (texto == null) {
            throw new IllegalArgumentException(
                    "O campo " + campo + " é obrigatório."
            );
        }

        String textoNormalizado = NormalizadorTexto.normalizarEspacos(texto);

        if (textoNormalizado.isBlank()) {
            throw new IllegalArgumentException(
                    "O campo " + campo + " é obrigatório."
            );
        }

        return textoNormalizado;
     }
}
