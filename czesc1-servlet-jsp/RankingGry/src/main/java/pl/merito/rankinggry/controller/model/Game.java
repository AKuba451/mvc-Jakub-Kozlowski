package pl.merito.rankinggry.controller.model;

public class Game {
    private Long id;
    private String title;
    private Producer producer;
    private int year;
    private boolean Out = true;

    public Game() {
    }

    public Game(String title, Producer producer, int year) {
        this.title = title;
        this.producer = producer;
        this.year = year;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Producer getProducer() {
        return producer;
    }

    public void setProducer(Producer producer) {
        this.producer = producer;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    public boolean isOut() {
        return Out;
    }

    public void setOut(boolean out) {
        this.Out = out;
    }
}