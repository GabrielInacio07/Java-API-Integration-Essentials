package Desafios.D07;

public class Titulo {

    private String nome;
    private String descrição;
    private int ano;

    public Titulo(String nome, String descrição, int ano) {
        this.nome = nome;
        this.descrição = descrição;
        this.ano = ano;
    }

    public String getNome() {
        return nome;
    }

    public String getDescrição() {
        return descrição;
    }

    public int getAno() {
        return ano;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDescrição(String descrição) {
        this.descrição = descrição;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    @Override
    public String toString() {
        return "Titulo{" +
                "nome='" + nome + '\'' +
                ", descrição='" + descrição + '\'' +
                ", ano=" + ano +
                '}';
    }
}
