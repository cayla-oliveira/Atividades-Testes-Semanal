package cat2;

public class TelefoneEscritorio {
    String codigoAreaEscritorio;
    String numeroEscritorio;

    public TelefoneEscritorio() {
    }

    public String lerNumeroTelefone() {
        return "(" + codigoAreaEscritorio + ") " + numeroEscritorio;
    }
}