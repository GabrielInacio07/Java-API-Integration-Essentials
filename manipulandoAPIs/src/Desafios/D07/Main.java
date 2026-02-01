package Desafios.D07;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        FileWriter arquivo = null;

        String json = "";
        ArrayList<Titulo> listaDeFilmes = new ArrayList<>();

        Gson gson = new GsonBuilder()
                .setPrettyPrinting()
                .create();

        int inicializador = -1;

        try {
            arquivo = new FileWriter("desafio07.json");

            while (true) {

                System.out.println("\n===== MENU =====");
                System.out.println("1 - Criar título");
                System.out.println("2 - Consultar título");
                System.out.println("3 - Transformar títulos em JSON");
                System.out.println("4 - Consultar JSON gerado");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");

                inicializador = Integer.parseInt(input.nextLine());

                if (inicializador == 1) {
                    try {
                        System.out.print("Digite o nome do título: ");
                        String nome = input.nextLine();

                        System.out.print("Digite a descrição: ");
                        String descricao = input.nextLine();

                        System.out.print("Digite o ano: ");
                        int ano = Integer.parseInt(input.nextLine());

                        Titulo title = new Titulo(nome, descricao, ano);
                        listaDeFilmes.add(title);

                        System.out.println("✔ Título cadastrado com sucesso!");

                    } catch (NumberFormatException e) {
                        System.out.println("✖ Ano inválido. Digite apenas números.");
                    } catch (ExcpetionTitulo e) {
                        System.out.println("✖ " + e.getMessage());
                    }

                } else if (inicializador == 2) {
                    System.out.print("Digite o título para consulta (ou TODOS): ");
                    String opcaoConsulta = input.nextLine();

                    boolean encontrado = false;

                    if (opcaoConsulta.equalsIgnoreCase("TODOS")) {
                        for (Titulo item : listaDeFilmes) {
                            System.out.println(item);
                        }
                        encontrado = true;
                    } else {
                        for (Titulo item : listaDeFilmes) {
                            if (opcaoConsulta.equalsIgnoreCase(item.getNome())) {
                                System.out.println(item);
                                encontrado = true;
                            }
                        }
                    }

                    if (!encontrado) {
                        System.out.println("✖ Nenhum título encontrado.");
                    }

                } else if (inicializador == 3) {
                    json = gson.toJson(listaDeFilmes);
                    arquivo.append(json).append("\n");
                    System.out.println("✔ JSON gerado e salvo no arquivo.");

                } else if (inicializador == 4) {
                    if (json.isEmpty()) {
                        System.out.println("✖ Nenhum JSON gerado ainda.");
                    } else {
                        System.out.println(json);
                    }

                } else if (inicializador == 0) {
                    System.out.println("Encerrando operação...");
                    break;
                } else {
                    System.out.println("✖ Opção inválida.");
                }
            }

        } catch (IOException e) {
            System.out.println("Erro ao manipular o arquivo.");
        } finally {
            try {
                if (arquivo != null) arquivo.close();
            } catch (IOException ignored) {}

            input.close();
        }
    }
}
