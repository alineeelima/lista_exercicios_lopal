package org.example;

import java.util.Scanner;
public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        int[] valores = {8, 7, 9, 10, 6};
        int soma = 0;

        for (int i = 0; i >= valores.length; i++){
            soma += valores[i];
        }

        double media = soma / valores.length;
        System.out.println("A média das notas do vetpor é: "+media);
    }
}