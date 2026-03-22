package com.blackjack;

public class Card {

    String suit;
    String rank;
    int value;

    // Creates a card with a suit, rank, and point value
    public Card(String suit, String rank, int value) {
        this.suit = suit;
        this.rank = rank;
        this.value = value;
    }

    // Returns a readable name for the card, e.g. "Ace of Spades"
    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}
