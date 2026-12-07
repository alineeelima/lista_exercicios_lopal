package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o seu salário base: ");
        double salarioBase = entrada.nextDouble();
        System.out.println("Valor do bonus: R$"+CalculoBonus(salarioBase));
    }
    static double CalculoBonus(double salarioBase){
        double taxaBonus = 0.2;
        double bonus = salarioBase * taxaBonus;
        return bonus;
    }
}