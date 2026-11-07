package main.player;

public class Batsman extends Player {
    private int ballsFaced;
    private int highestScore;

    public Batsman(String name, int jerseyNo, String country, int matchPlayed, int totalRuns,
                   int ballsFaced, int highestScore) {
        super(name, jerseyNo, country, matchPlayed, totalRuns, 0);
        this.ballsFaced = ballsFaced;
        this.highestScore = highestScore;
    }

    @Override
    public String getPlayerRole() {
        return "The player is a Batsman";
    }

    @Override
    public double calculateRating() {
        if (matchPlayed == 0) return 0;

        double battingAverage = (double) totalRuns / matchPlayed;

        double strikeRate = (ballsFaced == 0) ? 0 : ((double) totalRuns / ballsFaced) * 100;

        return (battingAverage * 0.7) + (strikeRate * 0.3);
    }

    public void displayBatsmanStats() {
        super.displayStats();
        System.out.println("Balls Faced   : " + ballsFaced);
        System.out.println("Highest Score : " + highestScore);
    }
}

