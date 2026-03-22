package com.blackjack;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {

    ArrayList<Card> cards;

    // Builds a full 52-card deck when the Deck is created
    public Deck() {
        cards = new ArrayList<>();

        String[] suits = {"Hearts", "Diamonds", "Clubs", "Spades"};
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10",
                          "Jack", "Queen", "King", "Ace"};

        for (String suit : suits) {
            for (String rank : ranks) {
                int value;
                if (rank.equals("Jack") || rank.equals("Queen") || rank.equals("King")) {
                    value = 10;
                } else if (rank.equals("Ace")) {
                    value = 11;
                } else {
                    value = Integer.parseInt(rank);
                }
                cards.add(new Card(suit, rank, value));
            }
        }
    }

    // Randomly shuffles all cards in the deck
    public void shuffle() {
        Collections.shuffle(cards);
    }

    // Removes and returns the top card from the deck
    public Card deal() {
        return cards.remove(0);
    }

    // Returns true if there are no cards left in the deck
    public boolean isEmpty() {
        return cards.isEmpty();
    }
}
