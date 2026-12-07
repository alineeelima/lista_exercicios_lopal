package org.example;
import java.util.Scanner;

public class Main {
    static void main(){
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite a sua idade: ");
        int idade = entrada.nextInt();
        System.out.println(VerificarIdade(idade));
    }
    public static boolean VerificarIdade(int idade) {
        if (idade >= 18) {
            return true;
        }
        return false;
    }
}