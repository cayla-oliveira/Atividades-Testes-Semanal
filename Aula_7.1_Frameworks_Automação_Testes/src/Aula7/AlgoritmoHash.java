package Aula7;

public enum AlgoritmoHash {
    SHA_256("SHA-256"),
    SHA_1("SHA-1"),
    MD5("MD5");

    private final String nomeJca;

    AlgoritmoHash(String nomeJca) {
        this.nomeJca = nomeJca;
    }

    public String getNomeJca() {
        return nomeJca;
    }
}