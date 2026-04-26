package org.example;

import java.util.Random;
public class UC2 {
    static boolean isHumanTurn;
    static char player1;
    static char player2;

    public static void main(String[] args) {
        tossAndAssignSymbols();
        displayTossResult();
    }


    static void tossAndAssignSymbols() {
        Random random = new Random();

        isHumanTurn = random.nextBoolean();

        if (isHumanTurn) {
            player1 = 'X';
            player2 = 'O';
        } else {
            player1 = 'O';
            player2 = 'X';
        }
    }

    // Displays the result of toss and assignments
    static void displayTossResult() {
        System.out.println("=== Toss Result ===");

        if (isHumanTurn) {
            System.out.println("Player 1 won the toss and will play first.");
        } else {
            System.out.println("Player 2 won the toss and will play first.");
        }

        System.out.println("Player1: " + player1);
        System.out.println("Player: " + player2);

        System.out.println("Current Turn: " + (isHumanTurn ? "Player1" : "Player2"));
    }
}
