package com.blackjack;

import java.util.ArrayList;

public class Hand {

    ArrayList<Card> cards;

    // Creates an empty hand
    public Hand() {
        cards = new ArrayList<>();
    }

    // Adds a card to the hand
    public void addCard(Card card) {
        cards.add(card);
    }

    // Calculates the total score, adjusting Aces from 11 to 1 if score exceeds 21
    public int getScore() {
        int score = 0;
        int aceCount = 0;

        for (Card card : cards) {
            score += card.value;
            if (card.rank.equals("Ace")) {
                aceCount++;
            }
        }

        // Drop an Ace from 11 to 1 each time the score busts
        while (score > 21 && aceCount > 0) {
            score -= 10;
            aceCount--;
        }

        return score;
    }

    // Returns true if the hand score is over 21
    public boolean isBust() {
        return getScore() > 21;
    }

    // Removes all cards from the hand to start a new round
    public void clear() {
        cards.clear();
    }

    // Prints all cards in the hand on one line
    public void showHand() {
        for (int i = 0; i < cards.size(); i++) {
            System.out.print(cards.get(i));
            if (i < cards.size() - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    // Returns how many cards are currently in the hand
    public int size() {
        return cards.size();
    }
}
