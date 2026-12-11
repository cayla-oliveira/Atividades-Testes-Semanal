package cat6;

public class Engenheiro extends Empregado {
    protected String nome;

    public Engenheiro(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }
}