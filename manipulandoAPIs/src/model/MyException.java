package model;

public class MyException extends RuntimeException {
    private String mensagem;

    public MyException(String mensagem){
        this.mensagem = mensagem;
    }

    @Override
    public String getMessage() {
        return this.mensagem;
    }
}
