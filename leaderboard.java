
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
    String badge;

    Player(int gameId ,String userName, String name,int score,int level,int matchesPlayed,int matchesWon,String country,int rank,String badge){
        this.gameId = gameId;
        this.userName = userName;
        this.name = name;
        this.score = score;
        this.level = level;
        this.matchesPlayed = matchesPlayed;
        this.matchesWon = matchesWon;
        this.country = country;
        this.rank = rank;
        this.badge=badge;
    }

}

public class leaderboard{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        System.out.println("Enter how many players data to be entered :");
        int n=sc.nextInt();
        System.out.println("");
        Player[] players=new Player[n];

        for(int i=0;i<n;i++){

            System.out.println("Enter Data of PLAYER "+ (i+1) +" !");

            //taking inputs
            System.out.println("Enter GameID : ");
            int gameId=sc.nextInt();
            System.out.println("Enter userName : ");
            sc.next();
            String userName=sc.nextLine();
            System.out.println("Enter name : ");
            String name=sc.nextLine();
            System.out.println("Enter score : ");
            int score=sc.nextInt();
            System.out.println("Enter level : ");
            int level=sc.nextInt();
            System.out.println("Enter matchesplayed : ");
            int matchesPlayed=sc.nextInt();
            System.out.println("Enter matcheswon : ");
            int matchesWon=sc.nextInt();
            System.out.println("Enter country : ");
            sc.next();
            String country=sc.nextLine();
            System.out.println("Enter rank : ");
            int rank=sc.nextInt();
            System.out.println("Enter badgesearned : ");
            sc.next();
            String badge=sc.nextLine();
            System.out.println("");


            players[i] = new Player(gameId , userName, name, score, level, matchesPlayed, matchesWon, country, rank, badge);


        }



        
    }
}