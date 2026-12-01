package moedas;

public interface ServicoCambio {
    double obterTaxaCambio(Moeda origem, Moeda destino);
}