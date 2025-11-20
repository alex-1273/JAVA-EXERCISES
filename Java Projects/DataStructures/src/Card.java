import java.util.Random;

public class Card implements Comparable<Card> {

    private int rank;
    private int suit;

    private static String[] ranks = { "2", "3", "4", "5", "6", "7", "8", "9", "10",
                                        "Jack", "Queen", "King", "Ace" };
    private static String[] suits = { "Spades", "Hearts", "Diamonds", "Clubs" };

    public Card() {
        Random random = new Random();
        this.rank = random.nextInt(Card.ranks.length);
        this.suit = random.nextInt(Card.suits.length);
    }

    public Card(int rank, int suit) {
        this.rank = rank;
        this.suit = suit;
    }

    public String getRank() {
        return Card.ranks[this.rank];
    }

    public String getSuit() {
        return Card.suits[this.suit];
    }

    public boolean isBiggerThan(Card anotherCard) {
        return this.rank > anotherCard.rank;
    }

    //ADDED FOR SUPERSNAP:
    public String getColour() {
        if (this.suit == 1 ||  this.suit == 2 )
            return "Red"; //diamonds and hearts
        else
            return "Black"; //spades and clubs
    }

    public String toString() {
        return getRank() + " of " + getSuit();
    }

    public int getRankValue() {
        return this.rank; // returns the internal integer rank value
    }

    public int compareTo(Card other) {
        return Integer.compare(this.rank, other.rank);
        }
    }
