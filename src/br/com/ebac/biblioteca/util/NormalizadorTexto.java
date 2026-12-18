package br.com.ebac.biblioteca.util;

import java.text.Normalizer;
import java.util.Locale;
import java.util.regex.Pattern;

public final class NormalizadorTexto {

    private static final Pattern ESPACOS_CONSECUTIVOS =
            Pattern.compile("\\s+", Pattern.UNICODE_CHARACTER_CLASS);

    private static final Pattern MARCAS_DIACRITICAS =
            Pattern.compile("\\p{M}+");

    private NormalizadorTexto() {

    }

    public static String normalizarEspacos(String texto) {
        if (texto == null) {
            throw new IllegalArgumentException("O texto não pode ser nulo.");
        }

        return ESPACOS_CONSECUTIVOS.matcher(texto)
                .replaceAll(" ")
                .strip();
    }

    public static String normalizarEmail(String email) {
        if (email == null) {
            throw new IllegalArgumentException("O e-mail não pode ser nulo.");
        }

        return email.strip().toLowerCase(Locale.ROOT);
    }

    public static String normalizarParaComparacao(String texto) {
        return Normalizer.normalize(
                normalizarEspacos(texto),
                Normalizer.Form.NFC
        ).toLowerCase(Locale.ROOT);
    }

    public static String normalizarParaPesquisa(String texto) {
        String textoNormalizado = normalizarParaComparacao(texto);

        String textoDecomposto = Normalizer.normalize(
                textoNormalizado,
                Normalizer.Form.NFD
        );

        return MARCAS_DIACRITICAS.matcher(textoDecomposto).replaceAll("");
    }
}
