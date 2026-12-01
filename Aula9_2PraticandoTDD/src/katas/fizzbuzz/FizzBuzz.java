package katas.fizzbuzz;

import java.util.ArrayList;
import java.util.List;

public class FizzBuzz {

    public String converter(int numero) {
        if (numero <= 0) {
            throw new IllegalArgumentException("Número deve ser positivo");
        }
        boolean div3 = numero % 3 == 0;
        boolean div5 = numero % 5 == 0;

        if (div3 && div5) {
            return "FizzBuzz";
        }
        if (div3) {
            return "Fizz";
        }
        if (div5) {
            return "Buzz";
        }
        return String.valueOf(numero);
    }

    public List<String> gerarAte(int limite) {
        List<String> lista = new ArrayList<>();
        for (int i = 1; i <= limite; i++) {
            lista.add(converter(i));
        }
        return lista;
    }
}