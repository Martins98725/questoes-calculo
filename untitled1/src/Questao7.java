public class Questao7 {
    private static final int T = 3;

    public static void main(String[] args) {
        System.out.println("\n--- Questão 7 (Resultados em Java para t = 3) ---");

        double numeroExemplo1 = 123.456;
        double numeroExemplo2 = 0.9876;
        double numeroExemplo3 = 54.3;
        double numeroExemplo4 = -87.65;

        System.out.println("Exemplo 1: " + numeroExemplo1);
        System.out.println("  Truncado:    " + truncar(numeroExemplo1, T));
        System.out.println("  Arredondado: " + arredondar(numeroExemplo1, T));
        System.out.println("--------------------");

        System.out.println("Exemplo 2: " + numeroExemplo2);
        System.out.println("  Truncado:    " + truncar(numeroExemplo2, T));
        System.out.println("  Arredondado: " + arredondar(numeroExemplo2, T));
        System.out.println("--------------------");

        System.out.println("Exemplo 3 (j <= t): " + numeroExemplo3);
        System.out.println("  Truncado:    " + truncar(numeroExemplo3, T));
        System.out.println("  Arredondado: " + arredondar(numeroExemplo3, T));
        System.out.println("--------------------");

        System.out.println("Exemplo 4 (negativo): " + numeroExemplo4);
        System.out.println("  Truncado:    " + truncar(numeroExemplo4, T));
        System.out.println("  Arredondado: " + arredondar(numeroExemplo4, T));

    }

    private static class NumeroNormalizado {
        double mantissa;
        int expoente;

        NumeroNormalizado(double mantissa, int expoente) {
            this.mantissa = mantissa;
            this.expoente = expoente;
        }
    }

    private static NumeroNormalizado normalizar(double numero) {
        if (numero == 0) {
            return new NumeroNormalizado(0, 0);
        }
        // Math.log10 nos ajuda a encontrar a ordem de magnitude
        int expoente = (int) Math.floor(Math.log10(Math.abs(numero))) + 1;
        double mantissa = numero / Math.pow(10, expoente);
        return new NumeroNormalizado(mantissa, expoente);
    }


    public static double truncar(double x, int t) {

        if (x == 0) return 0;

        NumeroNormalizado norm = normalizar(x);
        double escala = Math.pow(10, t);

        double sinal = Math.signum(norm.mantissa);


        double mantissaTruncada = Math.floor(Math.abs(norm.mantissa) * escala) / escala;


        return sinal * mantissaTruncada * Math.pow(10, norm.expoente);
    }


    public static double arredondar(double x, int t) {

        if (x == 0) return 0;

        NumeroNormalizado norm = normalizar(x);
        double escala = Math.pow(10, t);

        double sinal = Math.signum(norm.mantissa);


        double mantissaArredondada = Math.floor(Math.abs(norm.mantissa) * escala + 0.5) / escala;


        return sinal * mantissaArredondada * Math.pow(10, norm.expoente);
    }
}
