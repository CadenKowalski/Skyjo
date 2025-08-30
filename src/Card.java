import java.util.Objects;

public class Card {

    private final int value;
    private boolean isFaceUp;
    public boolean doesRepresentClearedCard;

    public Card(int value) {
        if (value < -2 || value > 12) {
            throw new IllegalArgumentException("Card value must be between -2 and 12, got: " + value);
        }

        this.value = value;
        this.isFaceUp = false;
        this.doesRepresentClearedCard = false;
    }

    /**
     * Get the numeric value of a crd
     * @return the numeric value of a card
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Determines whether a card is in its face-up orientation
     * @return whether the card is face-up
     */
    public boolean isFaceUp() {
        return this.isFaceUp;
    }

    /**
     * Flips a card to its face-up orientation
     */
    public void flipOver() {
        this.isFaceUp = true;
    }

    @Override
    public String toString() {
        return "Card {" +
                value + ", " + isFaceUp +
                "}";
    }

    @Override
    public boolean equals(Object otherObject) {
        if (this == otherObject) return true;
        if (otherObject == null || getClass() != otherObject.getClass()) return false;
        Card otherCard = (Card) otherObject;
        return value == otherCard.value && this.isFaceUp && otherCard.isFaceUp;
    }
}