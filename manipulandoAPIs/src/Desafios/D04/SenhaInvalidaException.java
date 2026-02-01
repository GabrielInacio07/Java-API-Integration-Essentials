package Desafios.D04;

public class SenhaInvalidaException extends RuntimeException {

    private final String senhaInformada;

    public SenhaInvalidaException(String message, String senhaInformada) {
        super(message);
        this.senhaInformada = senhaInformada;
    }

    public String getSenhaInformada() {
        return senhaInformada;
    }

    public void printExceptionDetails() {
        System.out.println(getMessage());
        System.out.println("Tamanho da senha: " + senhaInformada.length());
    }
}

