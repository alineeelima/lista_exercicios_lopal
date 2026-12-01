package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        double[][] areas = new double[5][5];
        double maior = -1;
        int regiao1 = -1;
        int regiao2 = -1;
        for (int i = 0; i < areas.length; i++) {
            for (int j = 0; j < areas[i].length; j++) {
                System.out.println("Informe a quantidade de focos de pragas na área ["+i+"]["+j+"]");
                areas[i][j] = entrada.nextDouble();
                if(areas[i][j] > maior){
                    maior = areas[i][j];
                    regiao1 = i;
                    regiao2 = j;
                }
            }
        }
        System.out.println("A área com maior focos de pragas foi: ["+regiao1+"]["+regiao2+"], com "+maior+" focos de pragas.");
        }
}
