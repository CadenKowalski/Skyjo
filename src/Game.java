import java.io.*;

public class Game {

    private Dealer dealer;
    private Player[] players;

    private boolean hasGameEnded = false;
    private Player firstPlayerOut;

    private static String[] names = {"Caden", "Gavin"};

    public Game(int numPlayers) {
        this.dealer = new Dealer();
        this.players = new Player[numPlayers];
        for (int i = 0; i < numPlayers; i++) {
            this.players[i] = new Player(names[i]);
        }
    }

    private void setUpGame() {
        Deck.shared.reset();
        this.dealer.dealHands(this.players);
    }

    public void startGameLoop() {
        this.setUpGame();
        while (!hasGameEnded) {
            for (Player player : this.players) {
                handleTurnFor(player);
                if (player.hasFlippedAllCards()) {
                    hasGameEnded = true;
                    this.firstPlayerOut = player;
                    break;
                }
            }
        }

        this.handleLastTurns();
        this.handleEndOfGame();
    }

    private static void handleTurnFor(Player player) {
        System.out.println("—————————————————————————————————————————————————");
        System.out.println("Discard Pile: " + Deck.shared.peekAtDiscardPile().getValue());
        System.out.print(player.name + "'s Hand (Total Face-Up Score: " + player.sumHand() + "):");
        System.out.println();
        System.out.println();
        player.printHand();

        int initialAction = getInitialActionFor(player);
        switch (initialAction) {
            case 1:
                handleDrawNewCard(player);
                break;
            case 2:
                handleTakeDiscardFor(player);
                break;
        }

        player.checkMatchingColumns();

        System.out.println(player.name + "'s Updated Hand:");
        System.out.println();
        player.printHand();
    }

    private static int getInitialActionFor(Player player) {
        System.out.println("Actions: ");
        System.out.println("1) Draw a new card");
        System.out.println("2) Take from the discard pile");
        System.out.print("Action: ");
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        while (true) {
            try {
                String line = reader.readLine();
                int action = Integer.parseInt(line);
                if (action == 1 || action == 2) {
                    return action;
                } else {
                    System.out.println("Action choice must be 1 or 2");
                    System.out.print("Action: ");
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Action choice must be an integer");
                System.out.print("Action: ");
            }
        }
    }

    private static void handleDrawNewCard(Player player) {
        Card drawnCard = player.drawNewCard();
        System.out.println("You drew a: " + drawnCard.getValue());
        System.out.println("Actions:");
        System.out.println("1) Replace the " + drawnCard.getValue() + " with a card from your hand");
        System.out.println("2) Discard the " + drawnCard.getValue() + " and flip over a card in your hand");
        System.out.print("Action: ");
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        while (true) {
            try {
                String line = reader.readLine();
                int action = Integer.parseInt(line);
                if (action == 1 || action == 2) {
                    switch (action) {
                        case 1:
                            handleReplaceCard(player, drawnCard);
                            break;
                        case 2:
                            handleDiscardCard(player, drawnCard);
                            break;
                    }
                    break;
                } else {
                    System.out.println("Action choice must be 1 or 2");
                    System.out.print("Action: ");
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Action choice must be an integer");
                System.out.print("Action: ");
            }
        }
    }

    private static void handleTakeDiscardFor(Player player) {
        Card takenCard = player.takeDiscard();
        int[] parts = getHandCoordinates("Choose which card to replace from your hand (row,column), ex. \"1,3\": ");
        player.swap(parts[0], parts[1], takenCard);
    }

    private static void handleDiscardCard(Player player, Card card) {
        player.discard(card);
        int[] parts = getHandCoordinates("Choose which card to flip from your hand (row,column), ex. \"1,3\": ");
        while (!player.flipCardAt(parts[0], parts[1])) {
            System.out.println("That card is already face-up");
            parts = getHandCoordinates("Choose which card to flip from your hand (row,column), ex. \"1,3\": ");
        }
    }

    private static void handleReplaceCard(Player player, Card takenCard) {
        int[] parts = getHandCoordinates("Choose which card to replace from your hand (row,column), ex. \"1,3\": ");
        player.swap(parts[0], parts[1], takenCard);
    }

    private static int[] getHandCoordinates(String prompt) {
        System.out.print(prompt);
        InputStreamReader input = new InputStreamReader(System.in);
        BufferedReader reader = new BufferedReader(input);

        while (true) {
            try {
                String line = reader.readLine();
                String[] parts = line.split(",");
                if (parts.length != 2) {
                    System.out.println("You must enter two numbers separated by a comma");
                    System.out.print(prompt);
                } else {
                    int row = Integer.parseInt(parts[0]);
                    int column = Integer.parseInt(parts[1]);
                    if (row >= 1 && row <= 3 && column >= 0 && column <= 4) {
                        return new int[]{row-1, column-1};
                    } else {
                        System.out.println("Row and column choice must be within valid bounds");
                        System.out.print(prompt);
                    }
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (NumberFormatException e) {
                System.out.println("Row and column choice must be an integer");
                System.out.print(prompt);
            }
        }
    }

    private void handleLastTurns() {
        for (Player player : this.players) {
            if (!player.equals(this.firstPlayerOut)) {
                handleTurnFor(player);
            }
        }
    }

    private void handleEndOfGame() {
        int lowestScore = 150;
        Player bestPlayer = this.players[0];
        System.out.println("—————————————————————————————————————————————————");
        for (Player player : this.players) {
            player.flipRemainingCards();
            player.sumHand();
            if (player.finalScore < lowestScore) {
                lowestScore = player.finalScore;
                bestPlayer = player;
            }

            System.out.println(player.name + "'s Final Hand:");
            player.printHand();
        }

        if (bestPlayer != this.firstPlayerOut) {
            this.firstPlayerOut.finalScore *= 2;
        }

        System.out.println("—————————————————————————————————————————————————");
        for (Player player : this.players) {
            System.out.println(player.name + "'s Final Score: " + player.finalScore);
        }
        System.out.println("—————————————————————————————————————————————————");
    }
}
