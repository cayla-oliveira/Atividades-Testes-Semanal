package kata5;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BerlinClockTest {

    private static final Pattern FORMATO_HORA = Pattern.compile("^(\\d{2}):(\\d{2}):(\\d{2})$");

    public String lampadaSegundos(int segundos) {
        validarIntervalo(segundos, 0, 59, "Segundos");
        return (segundos % 2 == 0) ? "Y" : "O";
    }

    public String linhaCincoHoras(int horas) {
        validarIntervalo(horas, 0, 24, "Horas");
        int acesas = horas / 5;
        return montarLinha(4, acesas, 'R');
    }

    public String linhaUmaHora(int horas) {
        validarIntervalo(horas, 0, 24, "Horas");
        int acesas = horas % 5;
        return montarLinha(4, acesas, 'R');
    }

    public String linhaCincoMinutos(int minutos) {
        validarIntervalo(minutos, 0, 59, "Minutos");
        int acesas = minutos / 5;
        StringBuilder sb = new StringBuilder(11);
        for (int i = 0; i < 11; i++) {
            if (i < acesas) {
                boolean marcaQuarto = (i == 2 || i == 5 || i == 8);
                sb.append(marcaQuarto ? 'R' : 'Y');
            } else {
                sb.append('O');
            }
        }
        return sb.toString();
    }

    public String linhaUmMinuto(int minutos) {
        validarIntervalo(minutos, 0, 59, "Minutos");
        int acesas = minutos % 5;
        return montarLinha(4, acesas, 'Y');
    }

    public String converterHorario(String horario) {
        if (horario == null) {
            throw new IllegalArgumentException("O horário não pode ser nulo.");
        }

        Matcher matcher = FORMATO_HORA.matcher(horario.trim());
        if (!matcher.matches()) {
            throw new IllegalArgumentException("Formato de horário inválido (esperado HH:MM:SS): " + horario);
        }

        int horas = Integer.parseInt(matcher.group(1));
        int minutos = Integer.parseInt(matcher.group(2));
        int segundos = Integer.parseInt(matcher.group(3));

        if (horas > 24 || (horas == 24 && (minutos > 0 || segundos > 0))) {
            throw new IllegalArgumentException("Horário fora do limite permitido (máximo 24:00:00): " + horario);
        }

        return String.join(
                System.lineSeparator(),
                lampadaSegundos(segundos),
                linhaCincoHoras(horas),
                linhaUmaHora(horas),
                linhaCincoMinutos(minutos),
                linhaUmMinuto(minutos)
        );
    }

    private String montarLinha(int totalLampadas, int acesas, char corAcesa) {
        StringBuilder sb = new StringBuilder(totalLampadas);
        for (int i = 0; i < totalLampadas; i++) {
            sb.append(i < acesas ? corAcesa : 'O');
        }
        return sb.toString();
    }

    private void validarIntervalo(int valor, int min, int max, String campo) {
        if (valor < min || valor > max) {
            throw new IllegalArgumentException(campo + " fora do intervalo (" + min + " a " + max + "): " + valor);
        }
    }
}