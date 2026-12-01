package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        double[][] areas = new double[7][4];
        double chuva1 = 0;
        double chuva2 = 0;
        double chuva3 = 0;
        double chuva4 = 0;
        for (int i = 0; i < areas.length; i++) {
            for (int j = 0; j < areas[i].length; j++) {
                int area = j+1;
                int dia = i+1;
                System.out.println("Informe a quantidade de chuva registrada na área " + area + " no " + dia + "° dia: ");
                areas[i][j] = entrada.nextDouble();
                if (j == 0) {
                    chuva1 += areas[i][j];
                } else if (j == 1) {
                    chuva2 += areas[i][j];
                } else if (j == 2) {
                    chuva3 += areas[i][j];
                } else if (j == 3) {
                    chuva4 += areas[i][j];
                }
            }
        }
        System.out.println("A quantiade total de chuva registrada na 1º área foi: " + chuva1);
        System.out.println("A quantiade total de chuva registrada na 2º área foi: " + chuva2);
        System.out.println("A quantiade total de chuva registrada na 3º área foi: " + chuva3);
        System.out.println("A quantiade total de chuva registrada na 4º área foi: " + chuva4);
        }
}
