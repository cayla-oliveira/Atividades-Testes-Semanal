public class Main {
    public static void main(String[] args) {
        CalculadoraPedidoRefatorado calcRef = new CalculadoraPedidoRefatorado();
        System.out.println(calcRef.gerarResumoPedido("Ana", "VIP", 200.0, 6, true));

        RelatorioAlunoRefatorado relRef = new RelatorioAlunoRefatorado();
        RelatorioAlunoRefatorado.NotasAluno dados = new RelatorioAlunoRefatorado.NotasAluno("Carlos", 8.0, 7.0, 7.5, 0.0, 0.0);
        relRef.imprimirBoletim(dados);
    }
}