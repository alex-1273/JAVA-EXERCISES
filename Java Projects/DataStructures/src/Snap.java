public class Snap {

    public static void main(String[] args) {

        Deck deck = new Deck();
        System.out.println("Shuffled deck:\n" + deck);

        Card card1, card2;
        int snaps = 0;
        int supersnaps = 0;

        card1 = deck.deal();
        System.out.println("\n");
        System.out.println("Card 1: " + card1);
        for (int i = 0; i < 41; i++) {
            card2 = deck.deal();
            System.out.println("Card 2: " + card2);

            //check for same rank
            if (card1.getRank().equals(card2.getRank())) {
                //check for same rank & same colour
                if (card1.getColour().equals(card2.getColour())) {
                    System.out.println("SUPERSNAP!");
                    supersnaps++;
                } else {
                    System.out.println("SNAP!");
                    snaps++;
                }
            }
        }
        System.out.println("Total SNAPS: " + snaps);
        System.out.println("Total SUPERSNAPS: " + supersnaps);
    }
}
