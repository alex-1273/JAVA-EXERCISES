import java.util.Arrays;

public class Hand {

    private static final int HANDSIZE = 5;
    private static Card[] hand = new Card[HANDSIZE];

    private static boolean inHand(Card aCard) {
        int index = 0;
        while (index < Hand.HANDSIZE && Hand.hand[index].compareTo(aCard) <= 0) {
            if (Hand.hand[index].compareTo(aCard) == 0) {
                return true;
            }
            index++;
        }
        return false;
    }

    public static void main(String[] args) {
        Card aCard;

        for (int i=0; i<Hand.HANDSIZE; i++) {
            Hand.hand[i] = new Card();
        }
        Arrays.sort(Hand.hand);

        System.out.println("My hand:\n");
        for (Card card : Hand.hand) {
            System.out.println(card);
        }

        System.out.println("\nSearching for equivalent ranks:");
        for (int i = 0; i < 10; i++) {
            aCard = new Card();
            System.out.println("Searching for " + aCard + ". . . " + Hand.inHand(aCard));
    }

}}
