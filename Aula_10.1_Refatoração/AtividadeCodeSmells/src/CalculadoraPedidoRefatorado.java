public class CalculadoraPedidoRefatorado {

    public enum TipoCliente {
        COMUM(1.0),
        VIP(0.90),
        FUNCIONARIO(0.80);

        private final double fatorDesconto;

        TipoCliente(double fatorDesconto) {
            this.fatorDesconto = fatorDesconto;
        }

        public double aplicarSobre(double valorBase) {
            return valorBase * fatorDesconto;
        }
    }

    public String gerarResumoPedido(String cliente, String tipoCliente, double valorBase, int itens, boolean cupom) {
        double total = calcularPrecoPorTipo(tipoCliente, valorBase);
        total = aplicarDescontoQuantidade(total, itens);
        total = aplicarCupom(total, cupom);
        return formatarResumo(cliente, tipoCliente, itens, total);
    }

    private double calcularPrecoPorTipo(String tipoCliente, double valorBase) {
        try {
            return TipoCliente.valueOf(tipoCliente.toUpperCase()).aplicarSobre(valorBase);
        } catch (IllegalArgumentException | NullPointerException e) {
            return 0.0;
        }
    }

    private double aplicarDescontoQuantidade(double total, int itens) {
        return (itens > 5) ? total * 0.95 : total;
    }

    private double aplicarCupom(double total, boolean cupom) {
        if (!cupom) {
            return total;
        }
        return Math.max(0.0, total - 15.0);
    }

    private String formatarResumo(String cliente, String tipoCliente, int itens, double total) {
        return new StringBuilder()
                .append("Cliente: ").append(cliente).append("\n")
                .append("Tipo: ").append(tipoCliente).append("\n")
                .append("Itens: ").append(itens).append("\n")
                .append("Total a pagar: R$ ").append(String.format("%.2f", total)).append("\n")
                .toString();
    }
}
