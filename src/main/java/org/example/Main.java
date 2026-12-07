package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite o valor da sua compra: ");
        double valor = entrada.nextDouble();
        System.out.println(CalcularTotal(valor));
    }
    public static double CalcularTotal(double valor) {
        int LIMITE = 200;
        double DESCONTO = 0.1;
        int SOMA = 15;
        if (valor > LIMITE) {
            return valor - (valor * DESCONTO);
        }
        return valor + SOMA;
    }
}