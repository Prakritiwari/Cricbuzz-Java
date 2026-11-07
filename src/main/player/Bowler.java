package main.player;

public class Bowler extends Player {
    private int ballsBowled;
    private int runsConceded;

    public Bowler(String name, int jerseyNo, String country, int matchPlayed, int totalWickets,
                  int ballsBowled, int runsConceded) {
        super(name, jerseyNo, country, matchPlayed, 0, totalWickets); // runs not important for bowler
        this.ballsBowled = ballsBowled;
        this.runsConceded = runsConceded;
    }

    @Override
    public String getPlayerRole() {
        return "This player is a Bowler";
    }

    @Override
    public double calculateRating() {
        if (matchPlayed == 0 || totalWickets == 0) return 0;
        double bowlingAverage = (double) runsConceded / totalWickets;
        double economy = (ballsBowled == 0) ? 0 : (double) runsConceded / (ballsBowled / 6.0);

        return (100.0 / bowlingAverage) + (50.0 / economy);
    }

    public void displayBowlerStats() {
        super.displayStats();
        System.out.println("Balls Bowled  : " + ballsBowled);
        System.out.println("Runs Conceded : " + runsConceded);
    }
}

