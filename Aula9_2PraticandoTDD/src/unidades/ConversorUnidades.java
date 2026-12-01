package unidades;

import java.util.Locale;

public class ConversorUnidades {

    public double converterComprimento(double valor, String origem, String de) {
        String uOrigem = normalizar(origem);
        String uDestino = normalizar(de);

        double metros = paraMetros(valor, uOrigem);
        return deMetros(metros, uDestino);
    }

    public double converterPeso(double valor, String origem, String de) {
        String uOrigem = normalizar(origem);
        String uDestino = normalizar(de);

        double gramas = paraGramas(valor, uOrigem);
        return deGramas(gramas, uDestino);
    }

    public double converterTemperatura(double valor, String origem, String de) {
        String uOrigem = normalizarTemperatura(origem);
        String uDestino = normalizarTemperatura(de);

        double celsius;
        switch (uOrigem) {
            case "C":
                celsius = valor;
                break;
            case "F":
                celsius = (valor - 32.0) * 5.0 / 9.0;
                break;
            case "K":
                if (valor < 0.0) {
                    throw new IllegalArgumentException("Temperatura em Kelvin não pode ser negativa");
                }
                celsius = valor - 273.15;
                break;
            default:
                throw new IllegalArgumentException("Unidade de temperatura inválida: " + origem);
        }

        if (celsius < -273.15) {
            throw new IllegalArgumentException("Temperatura abaixo do zero absoluto");
        }

        switch (uDestino) {
            case "C":
                return celsius;
            case "F":
                return (celsius * 9.0 / 5.0) + 32.0;
            case "K":
                return celsius + 273.15;
            default:
                throw new IllegalArgumentException("Unidade de temperatura inválida: " + de);
        }
    }

    private double paraMetros(double valor, String unidade) {
        switch (unidade) {
            case "m":
                return valor;
            case "km":
                return valor * 1000.0;
            case "cm":
                return valor / 100.0;
            case "mi":
                return valor * 1609.344;
            case "in":
                return valor * 0.0254;
            default:
                throw new IllegalArgumentException("Unidade de comprimento inválida: " + unidade);
        }
    }

    private double deMetros(double metros, String unidade) {
        switch (unidade) {
            case "m":
                return metros;
            case "km":
                return metros / 1000.0;
            case "cm":
                return metros * 100.0;
            case "mi":
                return metros / 1609.344;
            case "in":
                return metros / 0.0254;
            default:
                throw new IllegalArgumentException("Unidade de comprimento inválida: " + unidade);
        }
    }

    private double paraGramas(double valor, String unidade) {
        switch (unidade) {
            case "g":
                return valor;
            case "kg":
                return valor * 1000.0;
            case "lb":
                return valor * 453.59237;
            case "oz":
                return valor * 28.349523125;
            default:
                throw new IllegalArgumentException("Unidade de peso inválida: " + unidade);
        }
    }

    private double deGramas(double gramas, String unidade) {
        switch (unidade) {
            case "g":
                return gramas;
            case "kg":
                return gramas / 1000.0;
            case "lb":
                return gramas / 453.59237;
            case "oz":
                return gramas / 28.349523125;
            default:
                throw new IllegalArgumentException("Unidade de peso inválida: " + unidade);
        }
    }

    private String normalizar(String unidade) {
        if (unidade == null || unidade.isBlank()) {
            throw new IllegalArgumentException("Unidade não pode ser vazia");
        }
        return unidade.trim().toLowerCase(Locale.ROOT);
    }

    private String normalizarTemperatura(String unidade) {
        if (unidade == null || unidade.isBlank()) {
            throw new IllegalArgumentException("Unidade de temperatura não pode ser vazia");
        }
        return unidade.trim().toUpperCase(Locale.ROOT);
    }
}