
import java.util.Scanner;



class Player{
    
    int gameId;
    String userName;
    String name;

    int score;
    int level;
    int matchesPlayed;
    int matchesWon;

    String country;
    int rank;
    int badgesEarned;

    Player(int gameId ,String userName, String name,int score,int level,int matchesPlayed,int matchesWon,String country,int rank,int badgesEarned){
        this.gameId = gameId;
        this.userName = userName;
        this.name = name;
        this.score = score;
        this.level = level;
        this.matchesPlayed = matchesPlayed;
        this.matchesWon = matchesWon;
        this.country = country;
        this.rank = rank;
        this.badgesEarned=badgesEarned;
    }

}

public class Leaderboard{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter how many players data to be entered :");
        int n=sc.nextInt();
        Player[] players=new Player[n];

        for(int i=0;i<n;i++){
            int gameId=
            String userName;
            String name;
            int score;
            int level;
            int matchesPlayed;
            int matchesWon;
            String country;
            int rank;
            int badgesEarned;
        }


        
    }
}