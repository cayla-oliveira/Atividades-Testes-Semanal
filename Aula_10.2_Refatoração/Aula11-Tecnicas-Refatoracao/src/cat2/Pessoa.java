package cat2;

public class Pessoa {
    private final TelefoneEscritorio telefoneEscritorio = new TelefoneEscritorio();
    private String nome;

    public Pessoa(String nome, String codigoAreaEscritorio, String numeroEscritorio) {
        this.nome = nome;
        this.telefoneEscritorio.codigoAreaEscritorio = codigoAreaEscritorio;
        this.telefoneEscritorio.numeroEscritorio = numeroEscritorio;
    }

    public String getNome() {
        return nome;
    }

    public String lerNumeroTelefone() {
        return telefoneEscritorio.lerNumeroTelefone();
    }
}
