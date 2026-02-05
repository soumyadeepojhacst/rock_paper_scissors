package com.game;

import java.util.Random;
import java.util.Scanner;

public class RockPaperScissors {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int playerScore = 0;
        int computerScore = 0;

        String[] choices = {"Rock", "Paper", "Scissors"};

        System.out.println("🎮 ROCK PAPER SCISSORS – BATTLE ARENA 🎮");

        while (true) {
            System.out.println("\nChoose one:");
            System.out.println("1. Rock");
            System.out.println("2. Paper");
            System.out.println("3. Scissors");
            System.out.print("Your choice: ");

            int playerChoice = sc.nextInt();

            if (playerChoice < 1 || playerChoice > 3) {
                System.out.println("❌ Invalid choice! Try again.");
                continue;
            }

            int computerChoice = random.nextInt(3) + 1;

            System.out.println("You chose: " + choices[playerChoice - 1]);
            System.out.println("Computer chose: " + choices[computerChoice - 1]);

            if (playerChoice == computerChoice) {
                System.out.println("🤝 It's a Tie!");
            } 
            else if ((playerChoice == 1 && computerChoice == 3) ||
                     (playerChoice == 2 && computerChoice == 1) ||
                     (playerChoice == 3 && computerChoice == 2)) {

                System.out.println("🎉 You Win this round!");
                playerScore++;
            } 
            else {
                System.out.println("💻 Computer Wins this round!");
                computerScore++;
            }

            System.out.println("📊 Score → You: " + playerScore + " | Computer: " + computerScore);

            System.out.print("\nPlay again? (yes/no): ");
            sc.nextLine(); // clear buffer
            String playAgain = sc.nextLine();

            if (!playAgain.equalsIgnoreCase("yes")) {
                break;
            }
        }

        System.out.println("\n🏁 GAME OVER");
        System.out.println("Final Score → You: " + playerScore + " | Computer: " + computerScore);

        sc.close();
    }
}
