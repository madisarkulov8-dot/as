import Player.Player;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SportsClub {
    private String clubName;
    private List<Player> players;

    public SportsClub(String clubName) {
        this.clubName = clubName;
        this.players = new ArrayList<>();
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    // SEARCH
    public Player findPlayerByName(String name) {
        for (Player p : players) {
            if (p.getName().equalsIgnoreCase(name)) {
                return p;
            }
        }
        return null;
    }

    // FILTER
    public List<Player> getPlayersOlderThan(int age) {
        List<Player> result = new ArrayList<>();
        for (Player p : players) {
            if (p.getAge() > age) {
                result.add(p);
            } 
        }
        return result;
    }

    // SORT
    public void sortPlayersByAge() {
        players.sort(Comparator.comparingInt(Player::getAge));
    }

    @Override
    public String toString() {
        return "SportsClub{namge='" + clubName + "', players=" + players + "}";
    }
}
