package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a primeira nota: ");
        double nota1 = entrada.nextInt();
        System.out.println("Digite a segunda nota: ");
        double nota2 = entrada.nextInt();
        System.out.println("Digite a terceira nota: ");
        double nota3 = entrada.nextInt();
        double media = mediaNotas(nota1, nota2, nota3);
        System.out.println("A média das três notas é: "+media);
    }
    static double mediaNotas(double a, double b, double c) {
        double soma = a + b + c;
        double media = soma / 3;
        return media;
    }
}









