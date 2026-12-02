package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num1 = entrada.nextInt();
        System.out.println("Digite mais um número: ");
        int num2 = entrada.nextInt();
        System.out.println("Digite mais um número: ");
        int num3 = entrada.nextInt();
        maior(num1, num2, num3);
    }
    static void maior(int a, int b, int c) {
        int maior = -1111111;
        if (a > maior){
            maior = a;
        }
        if (b > maior){
            maior = b;
        }
        if (c > maior){
            maior = c;
        }
        System.out.println("O maior número é: "+maior);
    }
}









