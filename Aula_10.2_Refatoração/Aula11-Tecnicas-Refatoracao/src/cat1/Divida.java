package cat1;

public class Divida {
    private String nome;

    public Divida(String nome) {
        this.nome = nome;
    }

    public String gerarResumoDivida(double quantia) {
        String cabecalho = "=== EXTRATO DE DÍVIDA ===\n";
        // imprime os detalhes (trecho candidato a Extract Method)
        String detalhes = formatarDetalhes(quantia);
        return cabecalho + detalhes;
    }

    private String formatarDetalhes(double quantia) {
        return "Nome: " + nome + "\nQuantia: R$ " + quantia;
    }
}