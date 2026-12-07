package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a sua altura: ");
        double altura = entrada.nextDouble();
        System.out.println("Digite o seu peso: ");
        double peso = entrada.nextDouble();
        double imc = calcularIMC(peso, altura);
        System.out.println("O seu IMC é: " + imc);
    }
    static double calcularIMC(double peso, double altura) {
        return peso / (altura * altura);
    }
}










}









