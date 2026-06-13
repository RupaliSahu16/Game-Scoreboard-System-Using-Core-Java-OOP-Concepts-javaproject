import java.util.Scanner;

class Player {

    private int gameId;
    private String userName;
    private String name;
    private int score;
    private int level;
    private int matchesPlayed;
    private int matchesWon;
    private String country;

    Player(int gameId, String userName, String name,
           int score, int level,
           int matchesPlayed, int matchesWon,
           String country) {

        this.gameId = gameId;
        this.userName = userName;
        this.name = name;
        this.score = score;
        this.level = level;
        this.matchesPlayed = matchesPlayed;
        this.matchesWon = matchesWon;
        this.country = country;
    }

    public int getScore() {
        return score;
    }

    public String getUserName() {
        return userName;
    }

    public String getName() {
        return name;
    }

    public double getWinRate() {

        if (matchesPlayed == 0)
            return 0;
        return ((double) matchesWon / matchesPlayed) * 100;
    }

    public String getBadge() {

        if (score >= 1000)
            return "Legend";

        else if (score >= 700)
            return "Diamond";

        else if (score >= 400)
            return "Gold";

        else if (score >= 200)
            return "Silver";

        else
            return "Bronze";
    }

    public void displayPlayer() {

        System.out.println("--------------------------------");
        System.out.println("Game ID : " + gameId);
        System.out.println("Username : " + userName);
        System.out.println("Name : " + name);
        System.out.println("Score : " + score);
        System.out.println("Level : " + level);
        System.out.println("Country : " + country);
        System.out.println("Matches Played : " + matchesPlayed);
        System.out.println("Matches Won : " + matchesWon);
        System.out.printf("Win Rate : %.2f%%\n", getWinRate());
        System.out.println("Badge : " + getBadge());
    }
}

class Leaderboard {

    private Player[] players;

    Leaderboard(Player[] players) {
        this.players = players;
    }

    // sorting players according to score
    public void sortPlayers() {

        for (int i = 0; i < players.length - 1; i++) {
            for (int j = 0; j < players.length - i - 1; j++) {
                if (players[j].getScore() < players[j + 1].getScore()) {
                    Player temp = players[j];
                    players[j] = players[j + 1];
                    players[j + 1] = temp;
                }
            }
        }
    }

    public void displayLeaderboard() {

        sortPlayers();

        System.out.println("\n------ LEADERBOARD ------");
        System.out.println("Rank\tName\t\tScore\tBadge");

        for (int i = 0; i < players.length; i++) {
            System.out.println(
                    (i + 1) + "\t" +
                    players[i].getName() + "\t\t" +
                    players[i].getScore() + "\t" +
                    players[i].getBadge()
            );
        }
    }

    public void showTopPlayer() {

        sortPlayers();

        System.out.println("\nTop Player Details");
        players[0].displayPlayer();
    }

    // searching player by username
    public void searchPlayer(String username) {

        boolean found = false;

        for (int i = 0; i < players.length; i++) {

            if (players[i].getUserName().equalsIgnoreCase(username)) {

                System.out.println("\nPlayer Found");
                players[i].displayPlayer();
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Player not found");
        }
    }
}

public class GameLeaderboard{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of players : ");
        int n = sc.nextInt();
        sc.nextLine();

        Player[] players = new Player[n];

        // taking player details
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Player " + (i + 1));
            System.out.print("Game ID : ");
            int gameId = sc.nextInt();
            sc.nextLine();
            
            System.out.print("Username : ");
            String userName = sc.nextLine();

            System.out.print("Name : ");
            String name = sc.nextLine();

            System.out.print("Score : ");
            int score = sc.nextInt();

            System.out.print("Level : ");
            int level = sc.nextInt();

            System.out.print("Matches Played : ");
            int matchesPlayed = sc.nextInt();

            System.out.print("Matches Won : ");
            int matchesWon = sc.nextInt();
            sc.nextLine();

            System.out.print("Country : ");
            String country = sc.nextLine();

            players[i] = new Player(
                    gameId,
                    userName,
                    name,
                    score,
                    level,
                    matchesPlayed,
                    matchesWon,
                    country
            );
        }

        Leaderboard lb = new Leaderboard(players);

        int choice;

        do {

            System.out.println("\n1. Display Leaderboard");
            System.out.println("2. Show Top Player");
            System.out.println("3. Search Player");
            System.out.println("4. Exit");

            System.out.print("Enter choice : ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    lb.displayLeaderboard();
                    break;

                case 2:
                    lb.showTopPlayer();
                    break;

                case 3:
                    System.out.print("Enter username : ");
                    String username = sc.nextLine();
                    lb.searchPlayer(username);
                    break;

                case 4:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while (choice != 4);
    }
}