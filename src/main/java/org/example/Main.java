package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        double[][] areas = new double[4][12];
        double soma0 = 0;
        double soma1 = 0;
        double soma2 = 0;
        double soma3 = 0;
        double maior = -1;
        int numMaior = 0;
        for (int i = 0; i < areas.length; i++) {
            for (int j = 0; j < areas[i].length; j++) {
                int mes = j+1;
                int pomar = i+1;
                System.out.println("Informe a produção do " + pomar + "° pomar no " + mes + "° mês (em toneladas): ");
                areas[i][j] = entrada.nextDouble();
                if (i == 0) {
                    soma0 += areas[i][j];
                } else if (i == 1) {
                    soma1 += areas[i][j];
                } else if (i == 2) {
                    soma2 += areas[i][j];
                } else if (i == 3) {
                    soma3 += areas[i][j];
                }
            }
        }
        if (soma0 > maior) {
            maior = soma0;
            numMaior = 1;
        } else if (soma1 > maior) {
            maior = soma1;
            numMaior = 2;
        } else if (soma2 > maior) {
            maior = soma2;
            numMaior = 3;
        } else if (soma3 > maior) {
            maior = soma3;
            numMaior = 4;
        }
        System.out.println("O pomar com a maior produção foi o " + numMaior + "° com uma produção anual de " + maior + " toneladas");
    }
}
