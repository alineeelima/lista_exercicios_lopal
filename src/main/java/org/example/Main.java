package org.example;
import java.util.Scanner;
import java.io.*;

public class Main {
    Scanner entrada = new Scanner(System.in);
    int idade;

    void main() throws IOException {
        SalvarArquivo();
    }

    public void LerIdade(){
        System.out.println("Digite a sua idade: ");
        idade = entrada.nextInt();
    }
    public boolean ValidarIdade(){
        LerIdade();
        if (idade >= 18){
            return true;
        }
        return false;
    }
    public void SalvarArquivo() throws IOException {
        File arquivo = new File("cadastro.txt");
        try {
            FileWriter escritor = new FileWriter("cadastro.txt");
            if (ValidarIdade()){
                if (arquivo.exists()){
                    System.out.println("O arquivo já existe!");
                }else{
                    if (arquivo.createNewFile()){
                        System.out.println("Arquivo "+arquivo+" criado com sucesso!");
                    }else{
                        System.out.println("Falha ao criar o arquivo!");
                    }
                }
                escritor.write("Você pode realizar o cadastro!");
                escritor.close();
                System.out.println("Mensagem gravada com sucesso!");
            }else{
                if (arquivo.exists()){
                    System.out.println("O arquivo já existe!");
                }else{
                    if (arquivo.createNewFile()){
                        System.out.println("Arquivo "+arquivo+" criado com sucesso!");
                    }else{
                        System.out.println("Falha ao criar o arquivo!");
                    }
                }
                escritor.write("Você ainda não pode realizar o cadastro!");
                escritor.close();
                System.out.println("Mensagem gravada com sucesso!");
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}










