package Desafios.D06;

import java.io.FileWriter;
import java.io.IOException;

public class Main {

    public static void main(String[] args) throws IOException {

        FileWriter text = new FileWriter("arquivo.txt");
        text.write("Conteúdo a ser gravado no arquivo.");
        text.close();

    }
}
