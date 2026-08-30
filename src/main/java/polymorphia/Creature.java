package polymorphia;

public class Creature {
    private String name;
    private double health;

    public Creature(String name, double initialHealth) {
        this.name = name;
        this.health = initialHealth;
    }

    public String getName() {
        return this.name;
    }

    public double getHealth() {
        return this.health;
    }
}
