package Player;

import java.util.Objects;
import Sport.Sport;

public class Player {
    private int id;
    private String name;
    private int age;
    private String sport;

    public Player(String name, int age, String sport) {
        this.name = name;
        this.age = age;
        this.sport = sport;
    }

    public Player(int id, String name, int age, String sport) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sport = sport;
    }

    public void setId(int id) { this.id = id; }

    public Player() {}

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getSport() {
        return sport;
    }

    @Override
    public String toString() {
        return "Player.Player{name='" + name + "', age=" + age +
                ", sport=" + sport + "}";
    }

    // equals
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Player)) return false;
        Player player = (Player) o;
        return Objects.equals(name, player.name);
    }

    public int getId() { return id; }
    public void setName(String name) { this.name = name; }
    public void setAge(int age) { this.age = age; }
    public void setSport(String sport) { this.sport = sport; }


    // hashCode
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

