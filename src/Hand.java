import java.util.Arrays;

public class Hand {

    private Card[] cards;

    public Hand() {
        this.cards = new Card[12];
    }

    /**
     * Calculates the total value of the cards in the hand
     * @return the total value of the cards in the hand
     */
    public int totalValue() {
        int sum = 0;
        for (Card card : cards) {
            if (card.isFaceUp()) {
                sum += card.getValue();
            }
        }

        return sum;
    }

    /**
     * Returns a card from the hand at the specified coordinates
     * @param row the row of the target card
     * @param column the column of the target card
     * @return the card at the target coordinates
     */
    public Card getCardAt(int row, int column) {
        int targetCardIndex = getCardIndexFromCoordinates(row, column);
        return cards[targetCardIndex];
    }

    /**
     * Sets the list of cards for a hand
     * @param cards the list of cards
     */
    public void setCards(Card[] cards) {
        if (cards.length != 12) {
            throw new IllegalArgumentException("Hand must have 12 cards, got: " + cards.length);
        }

        this.cards = cards;
    }

    /**
     * Swaps a new card in for an old card at a target set of coordinates
     * @param row the row of the target old card to be swapped out
     * @param column the column of the target old card to be swapped out
     * @param newCard the new card to be swapped in
     * @return the old card
     */
    public Card swapCard(int row, int column, Card newCard) {
        if (newCard == null) {
            throw new IllegalArgumentException("New card must not be null");
        }

        int oldCardIndex = getCardIndexFromCoordinates(row, column);
        Card oldCard = this.cards[oldCardIndex];
        oldCard.flipOver();
        this.cards[oldCardIndex] = newCard;
        return oldCard;
    }

    /**
     * Translates a set of visual coordinates to a card's index in the hand's list of cards
     * @param row the row of the target card
     * @param column the column of the target card
     * @return the translated index of the target card in the hand's list of cards
     */
    private static int getCardIndexFromCoordinates(int row, int column) {
        if (areInvalidCoordinates(row, column)) {
            throw new IllegalArgumentException("Invalid coordinates. Row: " + row + ", Column: " + column);
        }

        return (4 * row) + column;
    }

    /**
     * Determines whether a set of coordinates are valid for a hand's visual representation
     * @param row the row of the target card
     * @param column the column of the target card
     * @return whether the set of coordinates is valid
     */
    private static boolean areInvalidCoordinates(int row, int column) {
        return row < 0 || row > 2 || column < 0 || column > 3;
    }

    /**
     * Generates a visual representation of a hand of cards
     * @return a string representation of a hand of cards
     */
    public String printVisualRepresentation() {
        StringBuilder builder = new StringBuilder();
        builder.append("   | 1 | 2 | 3 | 4 |\n");
        builder.append("———|———|———|———|———|\n");
        for (int i = 0; i < 3; i++) {
            builder.append(" ");
            builder.append(i+1);
            builder.append(" |");
            for (int j = 0; j < 4; j++) {
                Card card = this.cards[getCardIndexFromCoordinates(i, j)];
                builder.append(" ");
                if (card.isFaceUp()) {
                    builder.append(card.getValue());
                    if (String.valueOf(card.getValue()).length() < 2) {
                        builder.append(" ");
                    }
                } else if (card.doesRepresentClearedCard) {
                    builder.append("- ");
                } else {
                    builder.append("X ");
                }
                builder.append("|");
            }
            builder.append("\n");
            builder.append("———|———|———|———|———|\n");
        }

        return builder.toString();
    }

    @Override
    public String toString() {
        return "Hand {\n" +
                "\tcards = " + Arrays.toString(cards) +
                "\n}";
    }
}