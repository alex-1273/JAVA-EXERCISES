import java.util.Arrays;
import java.util.Comparator;

public class Cardball {

    public static void main(String[] args) {

        Deck deck = new Deck();

        //create two hands of 5 cards each
        Card[] player1 = new Card[5];
        Card[] player2 = new Card[5];

        //deal randomly
        for (int i = 0; i < 5; i++) {
            player1[i] = new Card();
            player2[i] = new Card();
        }

        //prints the unsorted decks of 5
        System.out.println("Player 1 unsorted hand: ");
        System.out.println(Arrays.toString(player1));

        System.out.println("Player 2 unsorted hand: ");
        System.out.println(Arrays.toString(player2));

        //sort hands by descending rank value
        Comparator<Card> descRankComp = new Comparator<Card>() {
            @Override
            public int compare(Card c1, Card c2) {
                return c1.getRank().compareTo(c2.getRank());
            }
        };

        Arrays.sort(player1, descRankComp);
        Arrays.sort(player2, descRankComp);

        System.out.println("Player 1 sorted hand: ");
        System.out.println(Arrays.toString(player1));

        System.out.println("Player 2 sorted hand: ");
        System.out.println(Arrays.toString(player2));

        //play 5 rounds
        int p1Goals = 0;
        int p2Goals = 0;

        System.out.println("\n Begin Comparison");

        for (int round = 0; round < 5; round++) {
            Card c1 = player1[round];
            Card c2 = player2[round];

            System.out.println("Round " + (round+1));
            System.out.println("Player 1 card: " + c1);
            System.out.println("Player 2 card: " + c2);
            //BEGIN COMPARISONS
            if (c1.getRankValue() > c2.getRankValue()) {
                p1Goals++;
                System.out.println("Player 1 earns one point");
            }
            else if (c1.getRankValue() < c2.getRankValue()) {
                p2Goals++;
                System.out.println("Player 2 earns one point");
            }
            else {
                System.out.println("Tie - no points awarded");
            }

            System.out.println();
        }

        System.out.println("\nResults:\n");
        System.out.println("Player 1 points: " + p1Goals);
        System.out.println("Player 2 points: " + p2Goals);

        if (p1Goals > p2Goals) {
            System.out.println("Player 1 wins");
        }
        else if (p2Goals > p1Goals) {
            System.out.println("Player 2 wins");
        }
        else {
            System.out.println("Draw");
        }
    }
}
