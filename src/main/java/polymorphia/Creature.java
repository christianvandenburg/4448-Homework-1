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

    public boolean setHealth(double damage) {
        this.health -= damage;
        return this.health <= 0;
    }

    public double getHealth() {
        return this.health;
    }
}
