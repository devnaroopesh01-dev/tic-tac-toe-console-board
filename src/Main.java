import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        String player1 = "Player 1";
        String player2 = "Player 2";

        String currentPlayer;
        char p1Symbol, p2Symbol;

        if (toss == 0) {
            currentPlayer = player1;
            p1Symbol = 'X';
            p2Symbol = 'O';
        } else {
            currentPlayer = player2;
            p2Symbol = 'X';
            p1Symbol = 'O';
        }

        System.out.println("Toss Result: " + currentPlayer + " starts first");
        System.out.println(player1 + " Symbol: " + p1Symbol);
        System.out.println(player2 + " Symbol: " + p2Symbol);
    }
}