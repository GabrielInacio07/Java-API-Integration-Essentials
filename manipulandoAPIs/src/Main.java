import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import model.Catalogo;
import model.MyException;
import model.Omdb;

import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Main {
    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner input = new Scanner(System.in);
        List<Catalogo> listaDeFilme = new ArrayList<>();
        String opcao = "";

        Gson gson = new GsonBuilder()
                .setFieldNamingPolicy(FieldNamingPolicy.UPPER_CAMEL_CASE)
                .setPrettyPrinting()
                .create();

        while (!opcao.equalsIgnoreCase("sair")) {

            System.out.println("Digite um filme para buscar ou 'sair':");
            opcao = input.nextLine();

            if (opcao.equalsIgnoreCase("sair")) {
                break;
            }

            String filme = opcao;

            String urlClient = "https://www.omdbapi.com/?t="
                    + filme.replace(" ", "+")
                    + "&apikey=d7b5168c";

            try {
                HttpClient client = HttpClient.newHttpClient();
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(URI.create(urlClient))
                        .build();

                HttpResponse<String> response =
                        client.send(request, HttpResponse.BodyHandlers.ofString());



                Omdb catalogoOmdb = gson.fromJson(response.body(), Omdb.class);
                Catalogo catalogo = new Catalogo(catalogoOmdb);

                System.out.println("Filme adicionado com sucesso!");
                listaDeFilme.add(catalogo);


            } catch (IllegalArgumentException e) {
                System.out.println("Erro na URL: " + e.getMessage());
            } catch (MyException e) {
                System.out.println(e.getMessage());
            }
        }

        System.out.println("\nLISTA FINAL DE FILMES:");
        listaDeFilme.forEach(elemento -> System.out.println(listaDeFilme));

        FileWriter arquivo = new FileWriter("catalogo.json");
        arquivo.write(gson.toJson(listaDeFilme));
        arquivo.close();

    }
}