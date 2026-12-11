package cat4;

import java.time.LocalDate;

public class OrcamentoTemporada {
    private static final LocalDate INICIO_VERAO = LocalDate.of(2026, 12, 21);
    private static final LocalDate FIM_VERAO = LocalDate.of(2027, 3, 20);
    private double taxaInverno = 50.0;
    private double precoServicoInverno = 30.0;
    private double taxaVerao = 40.0;

    public double calcularCobranca(LocalDate data, int quantidade) {
        if (naoEVerao(data)) {
            return precoDeInverno(quantidade);
        } else {
            return precoDeVerao(quantidade);
        }
    }

    private boolean naoEVerao(LocalDate data) {
        return data.isBefore(INICIO_VERAO) || data.isAfter(FIM_VERAO);
    }

    private double precoDeInverno(int quantidade) {
        return quantidade * taxaInverno + precoServicoInverno;
    }

    private double precoDeVerao(int quantidade) {
        return quantidade * taxaVerao;
    }
}