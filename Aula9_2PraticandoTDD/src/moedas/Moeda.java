package moedas;

import java.text.Normalizer;

public enum Moeda {
    BRL("BRL", "Real Brasileiro"),
    USD("USD", "Dólar Americano"),
    EUR("EUR", "Euro da União Europeia"),
    GBP("GBP", "Libra Esterlina"),
    JPY("JPY", "Iene Japonês"),
    AUD("AUD", "Dólar Australiano"),
    CAD("CAD", "Dólar Canadense"),
    CHF("CHF", "Franco Suíço"),
    CNY("CNY", "Yuan Chinês"),
    ARS("ARS", "Peso Argentino"),
    CLP("CLP", "Peso Chileno"),
    MXN("MXN", "Peso Mexicano");

    private final String codigo;
    private final String nomeAmigavel;

    Moeda(String codigo, String nomeAmigavel) {
        this.codigo = codigo;
        this.nomeAmigavel = nomeAmigavel;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNomeAmigavel() {
        return nomeAmigavel;
    }

    public static Moeda buscar(String entrada) {
        if (entrada == null || entrada.isBlank()) {
            throw new IllegalArgumentException("Moeda não pode ser vazia");
        }
        String normalizada = removerAcentos(entrada.trim()).toLowerCase();
        for (Moeda m : values()) {
            if (m.codigo.toLowerCase().equals(normalizada)
                    || removerAcentos(m.nomeAmigavel).toLowerCase().equals(normalizada)) {
                return m;
            }
        }
        throw new IllegalArgumentException("Moeda não suportada: " + entrada);
    }

    private static String removerAcentos(String texto) {
        return Normalizer.normalize(texto, Normalizer.Form.NFD)
                .replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
    }
}