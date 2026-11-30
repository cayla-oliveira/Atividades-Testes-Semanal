package kata6;

public class RegraPreco {

    private final int precoUnitario;
    private final int quantidadePromocao;
    private final int precoPromocao;

    public RegraPreco(int precoUnitario) {
        this(precoUnitario, 0, 0);
    }

    public RegraPreco(int precoUnitario, int quantidadePromocao, int precoPromocao) {
        if (precoUnitario < 0) {
            throw new IllegalArgumentException("O preço unitário não pode ser negativo.");
        }
        if (quantidadePromocao < 0 || precoPromocao < 0) {
            throw new IllegalArgumentException("Os valores da promoção não podem ser negativos.");
        }
        if (quantidadePromocao > 0 && precoPromocao == 0) {
            throw new IllegalArgumentException("O preço promocional deve ser maior que zero quando há quantidade promocional.");
        }
        if (quantidadePromocao == 0 && precoPromocao > 0) {
            throw new IllegalArgumentException("A quantidade promocional deve ser maior que zero quando há preço promocional.");
        }

        this.precoUnitario = precoUnitario;
        this.quantidadePromocao = quantidadePromocao;
        this.precoPromocao = precoPromocao;
    }

    public int calcularSubtotal(int quantidade) {
        if (quantidade < 0) {
            throw new IllegalArgumentException("A quantidade não pode ser negativa.");
        }
        if (quantidade == 0) {
            return 0;
        }
        if (quantidadePromocao > 0) {
            int gruposPromocionais = quantidade / quantidadePromocao;
            int itensAvulsos = quantidade % quantidadePromocao;
            return (gruposPromocionais * precoPromocao) + (itensAvulsos * precoUnitario);
        }
        return quantidade * precoUnitario;
    }
}