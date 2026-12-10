package org.example;
import java.util.Scanner;

public class Main {
    Scanner entrada = new Scanner(System.in);

    void main(){
        sistema();
    }


    public void sistema() {
        System.out.println("Digite o valor da venda: ");
        double valorVenda = entrada.nextDouble();
        double comissao = 0;
        if (valorVenda > 0 && valorVenda < 1000) {
            comissao = valorVenda * 0.05;
        } else if (valorVenda <= 5000){
            comissao = valorVenda * 0.10;
        } else {
            comissao = valorVenda * 0.15;
        }
        System.out.println("Comissão: R$" + comissao);
    }
}










