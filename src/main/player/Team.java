package main.player;

import java.util.ArrayList;

public class Team {
    public Team(String teamName) {
        this.teamName = teamName;
        this.captain = captain;
        this.vicecaptain = viceCaptain;
        players = new ArrayList<>();
        wins = 0;
    }

    private String teamName;
    private ArrayList<Player> players;
    private String captain;
    private String vicecaptain;
    private int wins;

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    public String getCaptain() {
        return captain;
    }

    public void setCaptain(String captain) {
        this.captain = captain;
    }

    public String getVicecaptain() {
        return vicecaptain;
    }

    public void setVicecaptain(String vicecaptain) {
        this.vicecaptain = vicecaptain;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }
}
