package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o primeiro valor: ");
        double num1 = entrada.nextDouble();
        System.out.println("Digite o segundo valor: ");
        int num2 = entrada.nextInt();
        System.out.println(multiplicacao(num1, num2));
    }
    public static double multiplicacao(double num1, int num2) {
        double resultado = num1 * num2;
        return resultado;
    }
}