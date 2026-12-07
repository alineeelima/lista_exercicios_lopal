
package org.example;
import java.util.Scanner;

public class Main {
    Scanner entrada = new Scanner(System.in);
    double[] notas = new double[5];

    void main() {
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Digite a " + (i + 1) + "° nota: ");
            notas[i] = entrada.nextDouble();

            while (notas[i] > 10 || notas[i] < 0) {
                System.out.println("Valor inválido! Digite novamente:");
                notas[i] = entrada.nextDouble();
            }
        }

        Resultados(notas);
    }

    public double CalculoSoma(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma;
    }

    public double CalculoMedia() {
        double media = CalculoSoma(notas) / notas.length;
        return media;
    }

    public double CalculoMaior(double[] notas) {
        double maior = notas[0];

        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > maior) {
                maior = notas[i];
            }
        }

        return maior;
    }

    public void Resultados(double[] notas) {
        System.out.println("A soma das notas é: " + CalculoSoma(notas));
        System.out.println("A média das notas é: " + CalculoMedia());
        System.out.println("A maior nota é: " + CalculoMaior(notas));
    }
}
 