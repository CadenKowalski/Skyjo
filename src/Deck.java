import java.util.ArrayList;
import java.util.Random;
import java.util.Stack;

public class Deck {

    private final Stack<Card> drawPile;
    private final Stack<Card> discardPile;

    public static Deck shared = new Deck();

    private Deck() {
        this.drawPile = new Stack<>();
        this.discardPile = new Stack<>();

        ArrayList<Card> cards = generateDeck();
        shuffle(cards);
        for (Card card : cards) {
            this.drawPile.push(card);
        }
    }

    /**
     * Draws a card from the top of the draw pile
     * @return the card taken from the draw pile
     */
    public Card drawNewCard() {
        return this.drawPile.pop();
    }

    /**
     * Takes the top card from the discard pile
     * @return the card taken from the top of the discard pile. Will be face-up already
     */
    public Card takeFromDiscard() {
        return this.discardPile.pop();
    }

    /**
     * Puts a card on the discard pile
     * @param card the face-up card to be discarded
     */
    public void discard(Card card) {
        if (card == null) {
            throw new IllegalArgumentException("Cannot discard a null card");
        }

        this.discardPile.push(card);
    }

    /**
     * Resets the deck to its original pre-game state
     */
    public void reset() {
        this.drawPile.clear();
        this.discardPile.clear();

        ArrayList<Card> cards = generateDeck();
        shuffle(cards);
        for (Card card : cards) {
            this.drawPile.push(card);
        }
    }

    /**
     * Displays the card on top of the discard pile without removing it
     * @return the card on top of the discard pile
     */
    public Card peekAtDiscardPile() {
        return this.discardPile.peek();
    }

    /**
     * Generates a standard deck of Skyjo cards
     * @return a list of cards in the deck
     */
    private static ArrayList<Card> generateDeck() {
        ArrayList<Card> deck = new ArrayList<>(150);

        // Add 10 cards for each value -1:12, excluding 0
        for (int i = -1; i < 13; i++) {
            for (int j = 0; j < 10; j++) {
                if (i != 0) {
                    deck.add(new Card(i));
                }
            }
        }

        // Add 15 cards for value 0
        for (int i = 0; i < 15; i++) {
            deck.add(new Card(0));
        }

        // Add 5 cards for value -2
        for (int i = 0; i < 5; i++) {
            deck.add(new Card(-2));
        }

        return deck;
    }

    /**
     * Shuffles a list of cards
     * @param deck the list of cards to be shuffled
     */
    private static void shuffle(ArrayList<Card> deck) {
        Random rand = new Random();
        for (int i = deck.size() - 1; i > 0; i--) {
            int j = rand.nextInt(i + 1);
            Card temp = deck.get(i);
            deck.set(i, deck.get(j));
            deck.set(j, temp);
        }
    }

    @Override
    public String toString() {
        return "Deck {\n" +
                "\t drawPile = " + drawPile + "\n" +
                "\t discardPile = " + discardPile +
                "\n}";
    }
}
