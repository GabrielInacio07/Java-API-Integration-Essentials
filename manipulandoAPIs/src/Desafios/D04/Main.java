package Desafios.D04;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String password;

        System.out.println("Digite sua senha");
        password = input.nextLine();

        try {
            System.out.println("Senha cadastrada: " + validaPassword(password));
        }catch (SenhaInvalidaException error){
            error.printExceptionDetails();
        }finally {
            input.close();
        }
    }

    public static String validaPassword(String password){

        if(password.length() < 8){
            throw new SenhaInvalidaException("Senha Inválida precisa ter no mínimo 8 caracter",password);
        }

        return password;
    }
}
