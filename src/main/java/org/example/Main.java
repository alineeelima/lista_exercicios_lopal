package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num1 = entrada.nextInt();
        System.out.println("Digite mais um número: ");
        int num2 = entrada.nextInt();
        int soma = somaDoisNum(num1,num2);
        System.out.println("A soma dos dois números é igual a: "+soma);
    }
    static int somaDoisNum(int a,int b){
        return a + b;
    }
}









