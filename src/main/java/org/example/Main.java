//Exercicio 06 - 07/12/2026
package org.example;
import java.util.Scanner;

public class Main {
    Scanner entrada = new Scanner(System.in);
    double[] notas = new double[5];

    void main() {
        System.out.println("Digite a sua renda mensal: ");
        double renda = entrada.nextDouble();
        System.out.println("Digite a sua idade: ");
        int idade = entrada.nextInt();
        System.out.println("Seu nome está limpo: ");
        boolean nomeLimpo = entrada.hasNextBoolean();
        System.out.println("Empréstimo aprovado: "+aprovarEmprestimo(renda, idade, nomeLimpo));
    }

    public static boolean aprovarEmprestimo(double renda, int idade, boolean nomeLimpo) {
        if (idade >= 18 && nomeLimpo && renda >=2500) {
            return true;
        }
        return false;
    }
}










