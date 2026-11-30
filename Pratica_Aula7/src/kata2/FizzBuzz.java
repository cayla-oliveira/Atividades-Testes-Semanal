package kata2;

public class FizzBuzz {

    public String converter(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("O número deve ser positivo: " + numero);
        }

        if (numero % 15 == 0) {
            return "FizzBuzz";
        }
        if (numero % 3 == 0) {
            return "Fizz";
        }
        if (numero % 5 == 0) {
            return "Buzz";
        }

        return String.valueOf(numero);
    }
}