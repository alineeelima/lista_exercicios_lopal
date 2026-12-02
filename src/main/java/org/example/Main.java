package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[] valores = {4, 7, 8, 11, 16, 20};
        int pares = 0;

        for (int i = 0; i < valores.length; i++){
            if (valores[i] % 2 == 0){
                pares++;
            }
        }
        System.out.println("A quantidade de números pares é: " +pares);


    }
}