//Exercicio 06 - 07/12/2026
package org.example;
import java.util.Scanner;

public class Main {
    Scanner entrada = new Scanner(System.in);
    double[] notas = new double[5];

    void main() {
        double[] turmaA = {7.5, 8.0, 6.5, 9.0};
        System.out.println("Turma A: ");
        Resultados(turmaA);
        double[] turmaB = {5.0, 6.0, 7.0, 8.0};
        System.out.println("Turma B:");
        Resultados(turmaB);
    }

    public double CalculoSoma(double[] notas) {
        double soma = 0;

        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        return soma;
    }

    public double CalculoMedia() {
        return CalculoSoma(notas)/ notas.length;
    }

    public void Resultados(double[] notas) {
        System.out.println("A soma das notas é: " + CalculoSoma(notas));
        System.out.println("A média das notas é: " + CalculoMedia());
    }
}










