package Desafios.D05;

import com.google.gson.FieldNamingPolicy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException, InterruptedException {

        Scanner input = new Scanner(System.in);
        System.out.println("Digite um usuário GITHUB para buscar:");
        String user = input.nextLine();

        String urlClient = "https://api.github.com/users/" + user;

        try{

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlClient))
                    .build();
            HttpResponse<String> response = client
                    .send(request, HttpResponse.BodyHandlers.ofString());

            Gson gson = new GsonBuilder()
                    .create();

            if(response.statusCode() == 404){
                throw new ErroConsultaGitHubException("Usuário não encontrado");
            }

            System.out.println("USUÁRIO: " + response.body());
        }catch (ErroConsultaGitHubException error){
            System.out.println(error.getMessage());
        }finally {
            input.close();
        }
    }

}
