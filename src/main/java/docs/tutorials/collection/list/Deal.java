package docs.tutorials.collection.list;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The following program uses the dealHand() method in combination with Collections.shuffle() to generate hands from
 * a normal 52-card deck.
 * The program takes two command-line arguments:
 *  1) the number of hands to deal and
 *  2) the number of cards in each hand.
 */
public class Deal {

    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("USAGE: Deal hands cards.");
            return;
        }
        int numHands = Integer.parseInt(args[0]);
        int cardsPerHand = Integer.parseInt(args[1]);

        // Make a normal 52-card deck.
        String[] suit = new String[] {
                "spades","hearts",
                "diamonds", "clubs"
        };

        String[] rank = new String[] {
          "ace", "2", "3", "4",
          "5", "6", "7", "8", "9", "10",
          "jack", "queen", "king"
        };

        List<String> deck = new ArrayList<>();
        for (int i=0; i<suit.length; i++)
            for (int j=0; j<rank.length; j++)
                deck.add(rank[j] + " of " + suit[i]);

        // Shuffle the deck.
        Collections.shuffle(deck);

        if (numHands * cardsPerHand > deck.size()) {
            System.out.println("Not enough cards.");
            return;
        }

        for (int i=0; i<numHands; i++) {
            System.out.println(dealHand(deck, cardsPerHand));
        }

    }

    public static <E> List<E> dealHand(List<E> deck, int n) {
        int deckSize = deck.size();
        List<E> handView = deck.subList(deckSize-n, deckSize);
        List<E> hand = new ArrayList<E>(handView);
        return hand;
    }

    /**
     * Although the subList() operation is extremely powerful, some care must be exercised when using it. The semantics of the List returned
     * by subList() become undefined if elements are added to or removed from the backing List in any way other than via the returned List.
     *
     * Thus, it's highly recommended that you use the List returned by subList() only as a transient object - to perform one or a sequence of range operations
     * on backing List. The longer you use the subList instance, the greater the probability that you'll compromise it by modifying the backing List directly or
     * through another subList() object.
     *
     * Note that it is legal to modify a sublist of a sublist and to continue using the original sublist (though not concurrently).
     */
}
