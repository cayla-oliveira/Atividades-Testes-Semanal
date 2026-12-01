package romanos;

import java.util.Map;

public class ConversorRomano {

    private static final int[] VALORES = {
        1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1
    };

    private static final String[] SIMBOLOS = {
        "M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"
    };

    private static final Map<Character, Integer> MAPA_ROMANO = Map.of(
        'I', 1,
        'V', 5,
        'X', 10,
        'L', 50,
        'C', 100,
        'D', 500,
        'M', 1000
    );

    public String paraRomano(int numero) {
        if (numero < 1 || numero > 3999) {
            throw new IllegalArgumentException("Número arábico deve estar entre 1 e 3999");
        }
        StringBuilder sb = new StringBuilder();
        int restante = numero;
        for (int i = 0; i < VALORES.length; i++) {
            while (restante >= VALORES[i]) {
                sb.append(SIMBOLOS[i]);
                restante -= VALORES[i];
            }
        }
        return sb.toString();
    }

    public int paraArabico(String romano) {
        if (romano == null || romano.isBlank()) {
            throw new IllegalArgumentException("Número romano inválido");
        }
        String texto = romano.trim().toUpperCase();
        int total = 0;

        for (int i = 0; i < texto.length(); i++) {
            Integer atual = MAPA_ROMANO.get(texto.charAt(i));
            if (atual == null) {
                throw new IllegalArgumentException("Caractere romano inválido em: " + romano);
            }
            if (i + 1 < texto.length()) {
                Integer proximo = MAPA_ROMANO.get(texto.charAt(i + 1));
                if (proximo == null) {
                    throw new IllegalArgumentException("Caractere romano inválido em: " + romano);
                }
                if (atual < proximo) {
                    total -= atual;
                } else {
                    total += atual;
                }
            } else {
                total += atual;
            }
        }

        if (total < 1 || total > 3999 || !paraRomano(total).equals(texto)) {
            throw new IllegalArgumentException("Representação romana inválida: " + romano);
        }

        return total;
    }
}
