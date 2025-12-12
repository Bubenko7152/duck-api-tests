package autotests.payloads;

public class DuckModel {

    private String name;
    private String color;
    private int height;
    private int weight;
    private String beakColor;

    public DuckModel() {
    }

    public DuckModel(String name, String color, int height, int weight, String beakColor) {
        this.name = name;
        this.color = color;
        this.height = height;
        this.weight = weight;
        this.beakColor = beakColor;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getHeight() {
        return height;
    }

    public int getWeight() {
        return weight;
    }

    public String getBeakColor() {
        return beakColor;
    }
}