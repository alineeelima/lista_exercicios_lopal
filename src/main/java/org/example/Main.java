package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[] valores = {1, 2, 3, 4, 5};

        for (int i = valores.length-1; i >= 0; i--){
            System.out.println(valores[i]);
        }
    }
}