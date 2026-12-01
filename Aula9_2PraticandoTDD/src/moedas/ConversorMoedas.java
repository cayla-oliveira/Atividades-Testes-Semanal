package moedas;

public class ConversorMoedas {

    private final ServicoCambio servicoCambio;

    public ConversorMoedas(ServicoCambio servicoCambio) {
        this.servicoCambio = servicoCambio;
    }

    public double converter(double valor, Moeda origem, Moeda destino) {
        if (valor < 0) {
            throw new IllegalArgumentException("Valor não pode ser negativo");
        }
        if (origem == null || destino == null) {
            throw new IllegalArgumentException("Moedas de origem e destino são obrigatórias");
        }
        if (origem == destino) {
            return valor;
        }
        double taxa = servicoCambio.obterTaxaCambio(origem, destino);
        if (taxa <= 0) {
            throw new IllegalStateException("Taxa de câmbio inválida");
        }
        return valor * taxa;
    }

    public double converterPorNomeOuCodigo(double valor, String origem, String destino) {
        return converter(valor, Moeda.buscar(origem), Moeda.buscar(destino));
    }
}