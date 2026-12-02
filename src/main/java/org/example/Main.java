package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[][] valores = new int[3][3];
        int quantOitos = 0;

        for (int i = 0; i < valores.length; i++){
            for (int j = 0; j < valores[i].length; j++){
                System.out.println("Digite um valor: ");
                valores[i][j] = entrada.nextInt();
                if(valores[i][j] == 8){
                    quantOitos ++;
                }
            }
        }
        System.out.println("Foram encontrador "+quantOitos+" números oito");
    }
}