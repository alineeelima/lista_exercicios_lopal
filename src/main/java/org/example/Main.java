package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        int item;
        for(item = 1; item <= 15;item ++){
            System.out.println("Digite o "+item+"° item: ");
            String produto = entrada.nextLine();
            System.out.println("Item verificado com sucesso!");
            System.out.println(item+"° = "+produto);
        }
    }
}