package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[][] valores = new int[3][3];
        int maior = -111111111;

        for (int i = 0; i < valores.length; i++){
            for (int j = 0; j < valores[i].length; j++){
                System.out.println("Digite um valor: ");
                valores[i][j] = entrada.nextInt();
                if  (valores[i][j] > maior){
                    maior = valores[i][j];
                }
            }
        }
        System.out.println("O maior valor da matriz é: "+maior);
    }
}