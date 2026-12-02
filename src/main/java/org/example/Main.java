package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[][] valores = new int[3][3];
        int pares = 0;

        for (int i = 0; i < valores.length; i++){
            for (int j = 0; j < valores[i].length; j++){
                System.out.println("Digite um valor: ");
                valores[i][j] = entrada.nextInt();
                if (valores[i][j]%2 == 0){
                    pares++;
                }
            }
        }
        System.out.println("A quantidade de números pares na matriz é: "+pares);
    }
}