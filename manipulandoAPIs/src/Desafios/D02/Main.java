package Desafios.D02;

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

        System.out.println("Digite entre 1 a 10, para exibir um USER: ");
        String user = input.nextLine();

        String urlClient = "https://jsonplaceholder.typicode.com/users/" + user;

        HttpClient client = HttpClient.newHttpClient();
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(urlClient))
                .build();
        HttpResponse<String> response = client
                .send(request, HttpResponse.BodyHandlers.ofString());
        System.out.println(response.body());



        Gson gsonObject = new Gson();
        People usuario = gsonObject.fromJson(response.body(),People.class);
        System.out.println(usuario);

        User userClass = new User(usuario);
        System.out.println(userClass);

    }
}
