public class CalculadoraPedido {

    public String gerarResumoPedido(String cliente, String tipoCliente, double valorBase, int itens, boolean cupom) {
        double total = 0.0;

        if ("COMUM".equalsIgnoreCase(tipoCliente)) {
            total = valorBase;
            if (itens > 5) {
                total = total - (total * 0.05);
            }
        } else if ("VIP".equalsIgnoreCase(tipoCliente)) {
            total = valorBase * 0.90;
            if (itens > 5) {
                total = total - (total * 0.05);
            }
        } else if ("FUNCIONARIO".equalsIgnoreCase(tipoCliente)) {
            total = valorBase * 0.80;
            if (itens > 5) {
                total = total - (total * 0.05);
            }
        }

        if (cupom) {
            total = total - 15.0;
            if (total < 0) {
                total = 0;
            }
        }

        StringBuilder sb = new StringBuilder();
        sb.append("Cliente: ").append(cliente).append("\n");
        sb.append("Tipo: ").append(tipoCliente).append("\n");
        sb.append("Itens: ").append(itens).append("\n");
        sb.append("Total a pagar: R$ ").append(String.format("%.2f", total)).append("\n");
        return sb.toString();
    }
}