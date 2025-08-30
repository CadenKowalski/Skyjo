/**
 * Game loop facing actor representing the dealer
 */
public class Dealer {

    /**
     * Game loop facing action for dealing 12 cards to each provided hand and discarding the first card
     * @param players the players to which hands should be dealt
     */
    public void dealHands(Player[] players) {
        Card[][] dealtCards = new Card[players.length][12];
        for (int i = 0; i < 12; i++) {
            for (int j = 0; j < players.length; j++) {
                dealtCards[j][i] = Deck.shared.drawNewCard();
            }
        }
        for (int i = 0; i < players.length; i++) {
            players[i].dealCards(dealtCards[i]);
        }

        Card firstDiscard = Deck.shared.drawNewCard();
        firstDiscard.flipOver();
        Deck.shared.discard(firstDiscard);
    }

    /**
     * Game loop facing action for resetting the deck state
     */
    public void resetDeck() {
        Deck.shared.reset();
    }
}
