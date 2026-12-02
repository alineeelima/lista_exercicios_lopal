package org.example;
import java.util.Scanner;

public class Main {
    static void main() {
        Scanner entrada = new Scanner(System.in);
        System.out.println("Digite uma temperaturaem graus Celsius: ");
        double celsius = entrada.nextInt();
        double f = CelsiusFahrenheit(celsius);
        System.out.println("A temperatura em Fahrenheit é: "+f);
    }
    static double CelsiusFahrenheit(double a){
        double f = a * 1.8 + 32;
        return f;
    }
}









