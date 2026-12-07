package org.example;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a base: ");
        int base = entrada.nextInt();
        System.out.println("Digite o expoente: ");
        int expoente = entrada.nextInt();
        calcularPotencia(base, expoente);
    }
    static void calcularPotencia(int a, int b){
        int resultado = (int) Math.pow(a, b);
        System.out.println("O resultado de "+a+" elevado a "+b+" é: "+resultado);
    }
}










}









