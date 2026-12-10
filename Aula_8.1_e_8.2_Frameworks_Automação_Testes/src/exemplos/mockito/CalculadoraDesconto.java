package exemplos.mockito;

public class CalculadoraDesconto {
    private final ServicoTaxa servicoTaxa;

    public CalculadoraDesconto(ServicoTaxa servicoTaxa) {
        this.servicoTaxa = servicoTaxa;
    }

    public double calcularPrecoFinal(double valorOriginal, String codigoCliente) {
        double desconto = servicoTaxa.buscarPercentagemDesconto(codigoCliente);
        return valorOriginal - (valorOriginal * desconto);
    }
}