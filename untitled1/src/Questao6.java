//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Questao6 {
    public static void main(String[] args) {
        System.out.println("--- Questão 6 (Resultados em Java) ---");


        int n_a = 100000;
        double x_a = 0.1;
        double resultado_a = calcularSubtracaoDaSoma(n_a, x_a);

        System.out.println("a) Para n = " + n_a + " e x = " + x_a + ":");
        System.out.println("   A soma de x, n vezes, resultou em: " + (10000.0 - resultado_a));

        System.out.println("   O resultado final (S) é: " + resultado_a);
        System.out.println();


        int n_b = 80000;
        double x_b = 0.125;
        double resultado_b = calcularSubtracaoDaSoma(n_b, x_b);

        System.out.println("b) Para n = " + n_b + " e x = " + x_b + ":");
        System.out.println("   A soma de x, n vezes, resultou em: " + (10000.0 - resultado_b));

        System.out.println("   O resultado final (S) é: " + resultado_b);
    }

    public static double calcularSubtracaoDaSoma(int n, double x) {
        double somaTotal = 0.0;


        for (int i = 0; i < n; i++) {
            somaTotal += x;
        }

        double resultadoFinal = 10000.0 - somaTotal;
        return resultadoFinal;
    }
}