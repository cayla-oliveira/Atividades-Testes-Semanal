package cat3;

public class Fisica {
    private static final double CONSTANTE_GRAVITACIONAL = 9.81;

    public double energiaPotencial(double massa, double altura) {
        return massa * CONSTANTE_GRAVITACIONAL * altura;
    }
}