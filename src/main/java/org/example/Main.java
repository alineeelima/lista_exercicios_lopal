package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        int resposta = 2;
        int quantidade = 0;
        double soma = 0;
        while (resposta != 0){
            System.out.println("Deseja adicionar mais uma compra (Digite 0 para não e 1 para sim)? ");
            resposta = entrada.nextInt();
            if (resposta == 1){
                System.out.println("Digite o valor da compra (em R$): ");
                soma += entrada.nextDouble();
                quantidade ++;
            }else if(resposta == 0){
                System.out.println("Total de comprad registradas: "+quantidade);
                System.out.println("Faturamento total: R$"+soma);
            }else{
                System.out.println("Resposta inválida!");
            }
        }
    }
}