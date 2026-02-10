import Player.Player;
import Sport.Sport;

public class ProPlayer extends Player {
    private double salary;

    public ProPlayer(String name, int age, String sport, double salary) {
        super(name, age, sport);
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "ProfessionalPlayer{name='" + getName() +
                "', age=" + getAge() +
                ", sport=" + getSport() +
                ", salary=" + salary + "}";
    }
}
