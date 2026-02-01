package Desafios.D03;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int numero;
        int divisor;
        int resultado;

        System.out.println("=====Divisor=====");

        System.out.println("Digite o numero: ");
        numero = Integer.parseInt(input.nextLine());

        System.out.println("Digite o Divisor numero: ");
        divisor = Integer.parseInt(input.nextLine());

        try {
            resultado = comparaNumbers(numero,divisor);
            System.out.println("Resultado: " + resultado);
        }catch (NumberExceptions error){
            System.out.println("ERRO: " + error.getMessage());
        }finally {
            input.close();
        }

    }


    public static int comparaNumbers(int number,int divisor){
        if(divisor == 0 ){
            throw new NumberExceptions("O divisor não pode ser ZERO");
        }
        return number/divisor;
    }

}
