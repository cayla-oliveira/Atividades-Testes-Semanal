public class RelatorioAlunoRefatorado {

    public record NotasAluno(String nome, double n1, double n2, double n3, double rec1, double rec2) {}

    public void imprimirBoletim(NotasAluno aluno) {
        double mediaRegular = calcularMedia(aluno.n1(), aluno.n2(), aluno.n3());
        String situacaoRegular = classificarSituacao(mediaRegular);

        double mediaFinal = calcularMedia(mediaRegular, aluno.rec1(), aluno.rec2());
        String situacaoFinal = classificarSituacao(mediaFinal);

        System.out.println("=== BOLETIM ===");
        System.out.println("Aluno: " + aluno.nome());
        System.out.println("Média regular: " + mediaRegular + " - " + situacaoRegular);
        System.out.println("Média final: " + mediaFinal + " - " + situacaoFinal);
    }

    private double calcularMedia(double nota1, double nota2, double nota3) {
        return (nota1 + nota2 + nota3) / 3.0;
    }

    private String classificarSituacao(double media) {
        if (media >= 7.0) {
            return "APROVADO";
        }
        if (media >= 5.0) {
            return "RECUPERACAO";
        }
        return "REPROVADO";
    }
}