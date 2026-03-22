package com.blackjack;

import java.util.Scanner;

public class Game {

    Deck deck;
    Hand playerHand;
    Hand dealerHand;
    int playerChips;
    int currentBet;
    Scanner scanner;

    // Sets up the game with starting chips and empty hands
    public Game() {
        deck = new Deck();
        playerHand = new Hand();
        dealerHand = new Hand();
        playerChips = 500;
        currentBet = 0;
        scanner = new Scanner(System.in);
    }

    // Entry point: shows welcome message and loops through rounds until the player quits or runs out of chips
    public void start() {
        System.out.println("============================");
        System.out.println("   Welcome to BlackJack!    ");
        System.out.println("============================");
        System.out.println("You start with $" + playerChips + " chips.\n");

        while (playerChips > 0) {
            playRound();

            if (playerChips <= 0) {
                System.out.println("You have no chips left. Game over!");
                break;
            }

            System.out.print("\nPlay again? (yes/no): ");
            String answer = scanner.nextLine().trim().toLowerCase();
            if (answer.equals("no") || answer.equals("quit") || answer.equals("n")) {
                System.out.println("\nThanks for playing! You finished with $" + playerChips + " chips.");
                break;
            }
        }
    }

    // Runs a single round: betting, dealing, player turn, dealer turn, decide winner
    public void playRound() {
        System.out.println("\n----------------------------");
        System.out.println("Chips: $" + playerChips);

        // Ask for a valid bet
        currentBet = 0;
        while (currentBet < 1 || currentBet > playerChips) {
            System.out.print("Enter your bet (1 - " + playerChips + "): $");
            String input = scanner.nextLine().trim();
            try {
                currentBet = Integer.parseInt(input);
                if (currentBet < 1 || currentBet > playerChips) {
                    System.out.println("Bet must be between 1 and " + playerChips + ".");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        // Reset deck and hands for a fresh round
        deck = new Deck();
        deck.shuffle();
        playerHand.clear();
        dealerHand.clear();

        // Deal 2 cards to each
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());
        playerHand.addCard(deck.deal());
        dealerHand.addCard(deck.deal());

        // Show player's hand
        System.out.println("\nYour hand: ");
        playerHand.showHand();
        System.out.println("Your score: " + playerHand.getScore());

        // Show dealer's first card only; hide the second card
        System.out.println("\nDealer's hand: ");
        System.out.println(dealerHand.cards.get(0) + ", ??");

        // Player takes their turn
        playerTurn();

        // Only play dealer's turn if player didn't bust
        if (!playerHand.isBust()) {
            dealerTurn();
        }

        // Decide who wins
        decideWinner();
    }

    // Lets the player hit or stand until they stand or bust
    public void playerTurn() {
        while (true) {
            System.out.print("\n(H)it or (S)tand? ");
            String choice = scanner.nextLine().trim().toUpperCase();

            if (choice.equals("H")) {
                Card newCard = deck.deal();
                playerHand.addCard(newCard);
                System.out.println("You drew: " + newCard);
                System.out.print("Your hand: ");
                playerHand.showHand();
                System.out.println("Your score: " + playerHand.getScore());

                if (playerHand.isBust()) {
                    System.out.println("BUST! You went over 21.");
                    break;
                }
            } else if (choice.equals("S")) {
                System.out.println("You stand with " + playerHand.getScore() + ".");
                break;
            } else {
                System.out.println("Invalid input. Type H to hit or S to stand.");
            }
        }
    }

    // Reveals the dealer's hidden card and keeps hitting until score reaches 17 or more
    public void dealerTurn() {
        System.out.println("\nDealer reveals hidden card...");
        System.out.print("Dealer's hand: ");
        dealerHand.showHand();
        System.out.println("Dealer's score: " + dealerHand.getScore());

        while (dealerHand.getScore() < 17) {
            Card newCard = deck.deal();
            dealerHand.addCard(newCard);
            System.out.println("Dealer draws: " + newCard);
        }

        System.out.print("Dealer's final hand: ");
        dealerHand.showHand();
        System.out.println("Dealer's final score: " + dealerHand.getScore());
    }

    // Compares scores and updates chips — WIN adds the bet, LOSS deducts it, TIE refunds it
    public void decideWinner() {
        int playerScore = playerHand.getScore();
        int dealerScore = dealerHand.getScore();

        System.out.println("\n============================");

        if (playerHand.isBust()) {
            System.out.println("You busted! Dealer wins.");
            playerChips -= currentBet;
        } else if (dealerHand.isBust()) {
            System.out.println("Dealer busted! You win!");
            playerChips += currentBet;
        } else if (playerScore > dealerScore) {
            System.out.println("You win! " + playerScore + " beats " + dealerScore + ".");
            playerChips += currentBet;
        } else if (dealerScore > playerScore) {
            System.out.println("Dealer wins! " + dealerScore + " beats " + playerScore + ".");
            playerChips -= currentBet;
        } else {
            System.out.println("It's a tie! Your bet is returned.");
        }

        System.out.println("Chips: $" + playerChips);
        System.out.println("============================");
    }
}
