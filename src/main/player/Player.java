package main.player;

abstract class Player {
    String name;
    int JerseyNo;
    String Country;
    int MatchPlayed;
    int TotalRuns;
    int TotalWickets;

    public Player(String name, int jerseyNo, String country, int matchPlayed, int totalRuns, int totalWickets) {
        this.name = name;
        this.jerseyNo = jerseyNo;
        this.country = country;
        this.matchPlayed = matchPlayed;
        this.totalRuns = totalRuns;
        this.totalWickets = totalWickets;
    }


    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Jersey No: " + jerseyNo);
        System.out.println("Country: " + country);
        System.out.println("Matches Played: " + matchPlayed);
        System.out.println("Total Runs: " + totalRuns);
        System.out.println("Total Wickets: " + totalWickets);

    }

    public void displayStats() {
        System.out.println("\n----------------------------------------");
        System.out.println("📊 Player Statistics");
        System.out.println("----------------------------------------");
        System.out.println("Name         : " + name);
        System.out.println("Jersey No    : " + jerseyNo);
        System.out.println("Country      : " + country);
        System.out.println("Matches      : " + matchPlayed);
        System.out.println("Total Runs   : " + totalRuns);
        System.out.println("Total Wickets: " + totalWickets);
        System.out.println("Role         : " + getPlayerRole());
        System.out.println("Rating       : " + calculateRating());

        double runsPerMatch = (matchPlayed == 0) ? 0 : (double) totalRuns / matchPlayed;
        double wicketsPerMatch = (matchPlayed == 0) ? 0 : (double) totalWickets / matchPlayed;

        System.out.println("Runs/Match   : " + String.format("%.2f", runsPerMatch));
        System.out.println("Wickets/Match: " + String.format("%.2f", wicketsPerMatch));
        System.out.println("----------------------------------------\n");
    }


    public abstract String getPlayerRole();

    public abstract double calculateRating();


}
