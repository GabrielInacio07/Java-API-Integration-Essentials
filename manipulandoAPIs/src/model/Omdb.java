package model;

public record Omdb( String title, String year, String director) {

    public int compararYear(){
        return  Integer.parseInt(year);
    }
}
