package calculadora;

public class Calculadora {

    public int somar(int a, int b) {
        if (b > 0 && a > Integer.MAX_VALUE - b) {
            throw new ArithmeticException("Overflow na soma de inteiros");
        }
        if (b < 0 && a < Integer.MIN_VALUE - b) {
            throw new ArithmeticException("Underflow na soma de inteiros");
        }
        return a + b;
    }

    public double somar(double a, double b) {
        return a + b;
    }

    public double dividir(double dividendo, double divisor) {
        if (divisor == 0.0) {
            throw new IllegalArgumentException("Divisão por zero não é permitida");
        }
        return dividendo / divisor;
    }

    public double raizQuadrada(double valor) {
        if (valor < 0.0) {
            throw new IllegalArgumentException("Não existe raiz quadrada real de número negativo");
        }
        return Math.sqrt(valor);
    }
}