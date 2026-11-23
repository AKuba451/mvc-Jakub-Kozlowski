package pl.merito.rankinggry.controller.model;

public class Producer {
    private Long id;
    private String name;

    public Producer() { }

    public Producer(String name) {
        this.name = name;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
}