/**
 * Game loop facing actor representing a player in the game
 */
public class Player {

    public String name;
    private final Hand hand;
    public int finalScore;

    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
    }

    /**
     * Game loop facing action for summing the total value of the player's hand. Guesses that the score is final
     * @return the total value of all cards in the player's hand
     */
    public int sumHand() {
        int score = hand.totalValue();
        this.finalScore = score;
        return score;
    }

    /**
     * Game loop facing action for dealing the player a hand of cards
     * @param cards the hand of cards to be dealt to the player
     */
    public void dealCards(Card[] cards) {
        this.hand.setCards(cards);
    }

    /**
     * Game loop facing action for drawing a new card from the draw pile
     * @return the face-up card drawn from the draw pile
     */
    public Card drawNewCard() {
        Card drawnCard = Deck.shared.drawNewCard();
        drawnCard.flipOver();
        return drawnCard;
    }

    /**
     * Game loop facing action for taking a card from the discard pile
     * @return the face-up card taken from the discard pile
     */
    public Card takeDiscard() {
        return Deck.shared.takeFromDiscard();
    }

    /**
     * Game loop facing action for swapping a new card with a card in the Player's existing Hand. Discards the old card
     * @param row the row of the card to be swapped out
     * @param column the column of the card to be swapped in
     */
    public void swap(int row, int column, Card newCard) {
        Card oldCard = this.hand.swapCard(row, column, newCard);
        this.discard(oldCard);
    }

    /**
     * Game loop facing action for discarding a card from the Player's hand
     * @param card the card to be discarded
     */
    public void discard(Card card) {
        Deck.shared.discard(card);
    }

    /**
     * Game loop facing action for flipping a card to face-up
     * @param row the row of the target card
     * @param column the column of the target card
     */
    public boolean flipCardAt(int row, int column) {
        Card targetCard = this.hand.getCardAt(row, column);
        if (targetCard.isFaceUp()) {
            return false;
        }
        targetCard.flipOver();
        return true;
    }

    /**
     * Determines whether the cards in one column all match
     */
    public void checkMatchingColumns() {
        for (int column = 0; column < 4; column++) {
            Card card1 = this.hand.getCardAt(0, column);
            Card card2 = this.hand.getCardAt(1, column);
            Card card3 = this.hand.getCardAt(2, column);

            if (card1.equals(card2) && card2.equals(card3)) {
                handleMatchingColumn(column);
            }
        }
    }

    /**
     * Handles a matching column, which discards the cards in the column and replaces them with blank placeholders
     * @param column the column containing the matching cards
     */
    public void handleMatchingColumn(int column) {
        for (int row = 0; row < 3; row++) {
            Card clearedCardRepresentation = new Card(0);
            clearedCardRepresentation.doesRepresentClearedCard = true;
            Card cardToDiscard = this.hand.swapCard(row, column, clearedCardRepresentation);
            this.discard(cardToDiscard);
        }
    }

    /**
     * Determines whether the player has flipped over all of their cards, signaling the end of the game
     * @return whether the player has flipped over all of their cards
     */
    public boolean hasFlippedAllCards() {
        boolean hasFlippedAllCards = true;
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 4; column++) {
                Card card = this.hand.getCardAt(row, column);
                if (!card.isFaceUp() && !card.doesRepresentClearedCard) {
                    hasFlippedAllCards = false;
                }
            }
        }

        return hasFlippedAllCards;
    }

    /**
     * Flips over all of a player's remaining cards at the end of the game
     */
    public void flipRemainingCards() {
        for (int row = 0; row < 3; row++) {
            for (int column = 0; column < 4; column++) {
                Card card = this.hand.getCardAt(row, column);
                card.flipOver();
            }
        }
    }

    /**
     * Prints a visual representation of the player's hand
     */
    public void printHand() {
        System.out.println(this.hand.printVisualRepresentation());
    }
}
