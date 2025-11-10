package org.example;

public class Juego {

    int id_game;
    String title;
    String developer;
    String publisher;
    String europe_pal;
    String japan;
    String north_america;

    public int getId_game() {
        return id_game;
    }

    public void setId_game(int id_game) {
        this.id_game = id_game;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDeveloper() {
        return developer;
    }

    public void setDeveloper(String developer) {
        this.developer = developer;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public String getEurope_pal() {
        return europe_pal;
    }

    public void setEurope_pal(String europe_pal) {
        this.europe_pal = europe_pal;
    }

    public String getJapan() {
        return japan;
    }

    public void setJapan(String japan) {
        this.japan = japan;
    }

    public String getNorth_america() {
        return north_america;
    }

    public void setNorth_america(String north_america) {
        this.north_america = north_america;
    }

    public Juego(int id_game, String title, String developer, String publisher, String europe_pal, String japan, String north_america) {
        this.id_game = id_game;
        this.title = title;
        this.developer = developer;
        this.publisher = publisher;
        this.europe_pal = europe_pal;
        this.japan = japan;
        this.north_america = north_america;
    }
}
