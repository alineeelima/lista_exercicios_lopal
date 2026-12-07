//Desafio final 03/11/2026

package org.example;

import java.io.*;

public class Main {

    public static void main(String[] args) {

        String caminhoArquivo = "C:/Users/53602007820/Downloads/ativos.csv";

        File arquivo = new File(caminhoArquivo);

        if(arquivo.exists()){

            System.out.println("O arquivo existe. Iniciado a leitura...");

            try(BufferedReader arquivoBuffer = new BufferedReader(new FileReader(arquivo))){

                String linha;

                int windows = 0;

                int linux = 0;

                int firewall = 0;

                int swit = 0;

                int router = 0;

                int impressora = 0;

                int camera = 0;

                int iot = 0;

                int storage = 0;

                while((linha = arquivoBuffer.readLine())!= null){

                    String[] campos = linha.split(",");

                    String sistema = campos[2];

                    if (sistema.equalsIgnoreCase("linux")) {

                        linux += 1;

                    }else if (sistema.equalsIgnoreCase("windows")) {

                        windows += 1;

                    }else if (sistema.equalsIgnoreCase("firewall")) {

                        firewall += 1;

                    }else if (sistema.equalsIgnoreCase("switch")) {

                        swit += 1;

                    }else if (sistema.equalsIgnoreCase("router")) {

                        router += 1;

                    }else if (sistema.equalsIgnoreCase("impressora")) {

                        impressora += 1;

                    }else if (sistema.equalsIgnoreCase("camera")) {

                        camera += 1;

                    }else if (sistema.equalsIgnoreCase("iot")) {

                        iot += 1;

                    }else if (sistema.equalsIgnoreCase("storage")){

                        storage += 1;

                    }

                }

                System.out.println("O número de dispositivos que utiliza o sistema operacional Linux é: "+linux);

                System.out.println("O número de dispositivos que utiliza o sistema operacional Windows é: "+windows);

                System.out.println("O número de dispositivos que utiliza o sistema operacional firewall é: "+firewall);

                System.out.println("O número de dispositivos que utiliza o sistema operacional switch é: "+swit);

                System.out.println("O número de dispositivos que utiliza o sistema operacional router é: "+router);

                System.out.println("O número de dispositivos que utiliza o sistema operacional impressora é: "+impressora);

                System.out.println("O número de dispositivos que utiliza o sistema operacional camera é: "+camera);

                System.out.println("O número de dispositivos que utiliza o sistema operacional IoT é: "+iot);

                System.out.println("O número de dispositivos que utiliza o sistema operacional storage é: "+storage);

                int total = linux + windows + firewall + swit + router + impressora + camera + iot + storage;

                System.out.println("O total de dispositivos registrados é: "+total);

                arquivoBuffer.close();

            }catch(IOException erro){

                System.out.println("Erro na leitura do arquivo"+erro.getMessage());

            }

        }else{

            System.out.println("O arquivo não existe.");

        }

    }

}










}









