package model;


public class Catalogo {
    private String titulo;
    private String ano;
    private String diretor;

    public Catalogo(Omdb catalogoOmdb) throws MyException {

        this.titulo = catalogoOmdb.title();

        if(catalogoOmdb.compararYear() < 2022){
            throw new MyException("Esse filme não é acima de 2022, não entrará no catalogo");
        }

        this.ano = catalogoOmdb.year();
        this.diretor = catalogoOmdb.director();
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAno() {
        return ano;
    }

    public String getDiretor() {
        return diretor;
    }


    @Override
    public String toString() {
        return "Catalogo{" +
                "titulo='" + titulo + '\'' +
                ", ano=" + ano +
                ", diretor='" + diretor + '\'' +
                '}';
    }
}
