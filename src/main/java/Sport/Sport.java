package Sport;

public class Sport {
    private String name;
    private int numberOfPlayers;

    public Sport(String name, int numberOfPlayers) {
        this.name = name;
        this.numberOfPlayers = numberOfPlayers;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }

    @Override
    public String toString() {
        return "Sport.Sport{name='" + name + "', players=" + numberOfPlayers + "}";
    }
}
