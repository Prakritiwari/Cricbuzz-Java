package main.player;

public class Allrounder extends Player {

    public Allrounder(String name, int jerseyNo, String country, int matchPlayed,
                      int totalRuns, int totalWickets) {
        super(name, jerseyNo, country, matchPlayed, totalRuns, totalWickets);
    }

    @Override
    public String getPlayerRole() {
        return "This player is an Allrounder";
    }

    @Override
    public double calculateRating() {
        if (matchPlayed == 0) return 0;
        double battingContribution = (double) totalRuns / matchPlayed;
        double bowlingContribution = ((double) totalWickets / matchPlayed) * 20;

        return (battingContribution * 0.6) + (bowlingContribution * 0.4);
    }

    public void displayAllrounderStats() {
        super.displayStats();
        System.out.println("Runs Scored   : " + totalRuns);
        System.out.println("Wickets Taken : " + totalWickets);
    }
}

