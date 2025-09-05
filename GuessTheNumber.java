package com.mycompany.guessthenumber;

import java.util.Scanner;

public class GuessTheNumber {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            int secretNumber = 7;  // fixed number between 1 and 10
            int guess = 0;
            
            System.out.println("Guess a number between 1 and 10:");
            
            // keep asking until correct
            while (guess != secretNumber) {
                guess = sc.nextInt();
                
                if (guess == secretNumber) {
                    System.out.println("Congratulations! You guessed it!");
                } else {
                    System.out.println("Try again!");
                }
            }
        } 
    }
}
