package dss.model;

public class Criterion {
    public int id;
    public String name;
    public String type;
    public String description;
    public double weight;

    public Criterion(int id, String name, String type, String description, double weight) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.description = description;
        this.weight = weight;
    }
}