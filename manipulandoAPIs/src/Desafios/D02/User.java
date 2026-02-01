package Desafios.D02;

public class User {
    //int id, String name, String username, String email,

    private int id;
    private String nome;
    private String nomeDoUsuario;
    private String email;


    public User(People people){
        this.id = people.id();
        this.nome = people.name();
        this.nomeDoUsuario = people.username();
        this.email = people.email();
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", nomeDoUsuario='" + nomeDoUsuario + '\'' +
                ", email='" + email + '\'' +
                '}';
    }
}
