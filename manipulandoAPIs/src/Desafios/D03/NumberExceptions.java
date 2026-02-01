package Desafios.D03;

public class NumberExceptions extends RuntimeException {
    String mensagem;

    public NumberExceptions(String message) {
        this.mensagem = message;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
