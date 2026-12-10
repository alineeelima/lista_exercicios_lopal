package org.example;
import java.util.Scanner;
import java.io.*;

public class Main {
    Scanner entrada = new Scanner(System.in);
    int idade;

    void main() throws IOException {
        lerAlunos();
    }

    public static void lerAlunos() {
        try (FileReader fr = new FileReader("alunos.txt");
             BufferedReader br = new BufferedReader(fr)) {

            String linha;

            while ((linha = br.readLine()) != null) {
                System.out.println(linha);
            }

        } catch (FileNotFoundException e) {
            System.out.println("Arquivo não encontrado!");

        } catch (IOException e) {
            System.out.println("Erro ao ler o arquivo!");
        }
    }
}










