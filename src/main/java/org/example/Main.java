package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite um número: ");
        int num = entrada.nextInt();
        int dobro = dobroNum(num);
        System.out.println("O dobro do número digitado é igual a: "+dobro);
    }
    static int dobroNum(int a){
        return a * 2;
    }
}









