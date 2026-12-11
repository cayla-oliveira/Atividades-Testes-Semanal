package cat2;

public class Pessoa {
    private String nome;
    private String codigoAreaEscritorio;
    private String numeroEscritorio;

    public Pessoa(String nome, String codigoAreaEscritorio, String numeroEscritorio) {
        this.nome = nome;
        this.codigoAreaEscritorio = codigoAreaEscritorio;
        this.numeroEscritorio = numeroEscritorio;
    }

    public String getNome() {
        return nome;
    }

    public String lerNumeroTelefone() {
        return "(" + codigoAreaEscritorio + ") " + numeroEscritorio;
    }
}
