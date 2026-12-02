package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        double[][] areas = new double[6][6];
        double soma0 = 0;
        double soma1 = 0;
        double soma2 = 0;
        double soma3 = 0;
        double soma4 = 0;
        double soma5 = 0;
        for (int i = 0; i < areas.length; i++) {
            for (int j = 0; j < areas[i].length; j++) {
                System.out.println("Informe o índice da fertilidade do solo da área ["+i+"]["+j+"]: ");
                areas[i][j] = entrada.nextDouble();
                if (i == 0){
                    soma0 += areas[i][j];
                }else if (i == 1){
                    soma1 += areas[i][j];
                }else if (i == 2){
                    soma2 += areas[i][j];
                }else if (i == 3){
                    soma3 += areas[i][j];
                }else if (i == 4){
                    soma4 += areas[i][j];
                }else if (i == 5){
                    soma5 += areas[i][j];
                }
            }
        }
        System.out.println("A soma da primeira linha foi: "+ soma0);
        System.out.println("A soma da segunda linha foi: "+ soma1);
        System.out.println("A soma da terceira linha foi: "+ soma2);
        System.out.println("A soma da quarta linha foi: "+ soma3);
        System.out.println("A soma da quinta linha foi: "+ soma4);
        System.out.println("A soma da sexta linha foi: "+ soma5);
        }
}
