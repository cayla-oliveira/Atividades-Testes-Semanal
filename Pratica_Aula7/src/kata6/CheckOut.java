package kata6;

import java.util.HashMap;
import java.util.Map;

public class CheckOut {

    private final Map<String, RegraPreco> regrasDePreco;
    private final Map<String, Integer> itensEscaneados = new HashMap<>();

    public CheckOut(Map<String, RegraPreco> regrasDePreco) {
        if (regrasDePreco == null || regrasDePreco.isEmpty()) {
            throw new IllegalArgumentException("As regras de preço não podem ser nulas ou vazias.");
        }
        this.regrasDePreco = Map.copyOf(regrasDePreco);
    }

    public void scan(String item) {
        if (item == null || item.isBlank()) {
            throw new IllegalArgumentException("O código do item não pode ser nulo ou vazio.");
        }
        String codigo = item.trim();
        if (!regrasDePreco.containsKey(codigo)) {
            throw new IllegalArgumentException("Item desconhecido ou sem regra de preço: " + codigo);
        }
        itensEscaneados.merge(codigo, 1, Integer::sum);
    }

    public int total() {
        int total = 0;
        for (Map.Entry<String, Integer> entrada : itensEscaneados.entrySet()) {
            String codigo = entrada.getKey();
            int quantidade = entrada.getValue();
            RegraPreco regra = regrasDePreco.get(codigo);
            total += regra.calcularSubtotal(quantidade);
        }
        return total;
    }
}