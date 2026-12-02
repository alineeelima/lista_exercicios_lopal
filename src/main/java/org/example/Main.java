package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = entrada.nextInt();
        calcularFatorial(num);
    }
    static void calcularFatorial(int a){
        int resultado = 1;
        for (int i = 1; i <= a; i++) {
            resultado *= i;
        }
        System.out.println("O resultado de "+a+"! é: "+resultado);
    }
}










}









