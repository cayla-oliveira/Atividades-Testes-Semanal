package kata1;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.regex.Pattern;

public class RomanNumerals {

    private static final int MIN_VALOR = 1;
    private static final int MAX_VALOR = 3999;

    // Formato canônico de algarismos romanos válidos de 1 a 3999
    private static final Pattern ROMANO_VALIDO = Pattern.compile(
            "^M{0,3}(CM|CD|D?C{0,3})(XC|XL|L?X{0,3})(IX|IV|V?I{0,3})$"
    );

    private static final Map<Integer, String> ARABICO_PARA_ROMANO = new LinkedHashMap<>();
    private static final Map<Character, Integer> ROMANO_PARA_ARABICO = Map.of(
            'I', 1,
            'V', 5,
            'X', 10,
            'L', 50,
            'C', 100,
            'D', 500,
            'M', 1000
    );

    static {
        ARABICO_PARA_ROMANO.put(1000, "M");
        ARABICO_PARA_ROMANO.put(900, "CM");
        ARABICO_PARA_ROMANO.put(500, "D");
        ARABICO_PARA_ROMANO.put(400, "CD");
        ARABICO_PARA_ROMANO.put(100, "C");
        ARABICO_PARA_ROMANO.put(90, "XC");
        ARABICO_PARA_ROMANO.put(50, "L");
        ARABICO_PARA_ROMANO.put(40, "XL");
        ARABICO_PARA_ROMANO.put(10, "X");
        ARABICO_PARA_ROMANO.put(9, "IX");
        ARABICO_PARA_ROMANO.put(5, "V");
        ARABICO_PARA_ROMANO.put(4, "IV");
        ARABICO_PARA_ROMANO.put(1, "I");
    }

    public String paraRomano(int numero) {
        if (numero < MIN_VALOR || numero > MAX_VALOR) {
            throw new IllegalArgumentException(
                    "Número fora do intervalo válido (" + MIN_VALOR + " a " + MAX_VALOR + "): " + numero
            );
        }

        StringBuilder resultado = new StringBuilder();
        int restante = numero;

        for (Map.Entry<Integer, String> entrada : ARABICO_PARA_ROMANO.entrySet()) {
            int valor = entrada.getKey();
            String simbolo = entrada.getValue();
            while (restante >= valor) {
                resultado.append(simbolo);
                restante -= valor;
            }
        }

        return resultado.toString();
    }

    public int paraArabico(String romano) {
        if (romano == null || romano.isBlank()) {
            throw new IllegalArgumentException("O algarismo romano não pode ser nulo ou vazio.");
        }

        String normalizado = romano.trim().toUpperCase();
        if (!ROMANO_VALIDO.matcher(normalizado).matches()) {
            throw new IllegalArgumentException("Algarismo romano inválido: " + romano);
        }

        int total = 0;
        int anterior = 0;

        for (int i = normalizado.length() - 1; i >= 0; i--) {
            char caractere = normalizado.charAt(i);
            Integer valorAtual = ROMANO_PARA_ARABICO.get(caractere);
            if (valorAtual == null) {
                throw new IllegalArgumentException("Caractere romano inválido: " + caractere);
            }

            if (valorAtual < anterior) {
                total -= valorAtual;
            } else {
                total += valorAtual;
                anterior = valorAtual;
            }
        }

        return total;
    }
}