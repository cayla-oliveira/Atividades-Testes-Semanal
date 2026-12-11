public class RelatorioAluno {

    public void imprimirBoletim(String nomeAluno, double n1, double n2, double n3, double rec1, double rec2) {
        double mediaRegular = (n1 + n2 + n3) / 3.0;
        String situacaoRegular;
        if (mediaRegular >= 7.0) {
            situacaoRegular = "APROVADO";
        } else if (mediaRegular >= 5.0) {
            situacaoRegular = "RECUPERACAO";
        } else {
            situacaoRegular = "REPROVADO";
        }

        double mediaFinal = (mediaRegular + rec1 + rec2) / 3.0;
        String situacaoFinal;
        if (mediaFinal >= 7.0) {
            situacaoFinal = "APROVADO";
        } else if (mediaFinal >= 5.0) {
            situacaoFinal = "RECUPERACAO";
        } else {
            situacaoFinal = "REPROVADO";
        }

        System.out.println("=== BOLETIM ===");
        System.out.println("Aluno: " + nomeAluno);
        System.out.println("Média regular: " + mediaRegular + " - " + situacaoRegular);
        System.out.println("Média final: " + mediaFinal + " - " + situacaoFinal);
    }
}