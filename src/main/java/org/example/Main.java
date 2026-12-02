package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[][] valores = new int[3][3];
        int soma0 = 0;
        int soma1 = 0;
        int soma2 = 0;

        for (int i = 0; i < valores.length; i++){
            for (int j = 0; j < valores[i].length; j++){
                System.out.println("Digite um valor: ");
                valores[i][j] = entrada.nextInt();
                if (i == 0) {
                    soma0 += valores[i][j];
                }else if (i == 1) {
                    soma1 += valores[i][j];
                }else if (i == 2) {
                    soma2 += valores[i][j];
                }
            }
        }
        System.out.println("A soma dos valores da primeira linha da matriz é: "+soma0);
        System.out.println("A soma dos valores da segunda linha da matriz é: "+soma1);
        System.out.println("A soma dos valores da terceira linha da matriz é: "+soma2);
    }
}