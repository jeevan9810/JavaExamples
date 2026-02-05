/**
 * NumberGuessingGame - Interactive number guessing game
 * 
 * This program demonstrates:
 * - while loops for game continuation
 * - if-else statements for comparison logic
 * - switch statements for menu handling
 * - break and continue for flow control
 * - Random number generation
 * - Input validation
 * - Game state management
 * - Score tracking and statistics
 */

import java.util.Scanner;
import java.util.Random;

public class NumberGuessingGame {
    
    private static final int MIN_NUMBER = 1;
    private static final int MAX_NUMBER = 100;
    private static final int MAX_ATTEMPTS = 10;
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();
        
        System.out.println("=== Number Guessing Game ===\n");
        
        // Game menu
        showGameMenu(scanner, random);
        
        scanner.close();
    }
    
    /**
     * Display game menu and handle user choice
     */
    static void showGameMenu(Scanner scanner, Random random) {
        while (true) {
            System.out.println("\n=== Game Menu ===");
            System.out.println("1. Play Easy Game (1-50)");
            System.out.println("2. Play Medium Game (1-100)");
            System.out.println("3. Play Hard Game (1-200)");
            System.out.println("4. Custom Range");
            System.out.println("5. View Statistics");
            System.out.println("6. Exit");
            System.out.print("Choose an option (1-6): ");
            
            String choice = scanner.nextLine().trim();
            
            switch (choice) {
                case "1":
                    playGame(scanner, random, 1, 50);
                    break;
                case "2":
                    playGame(scanner, random, MIN_NUMBER, MAX_NUMBER);
                    break;
                case "3":
                    playGame(scanner, random, 1, 200);
                    break;
                case "4":
                    playCustomGame(scanner, random);
                    break;
                case "5":
                    // Statistics would be tracked in a real implementation
                    System.out.println("Statistics feature coming soon!");
                    break;
                case "6":
                    System.out.println("Thanks for playing!");
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }
    }
    
    /**
     * Play the number guessing game
     */
    static void playGame(Scanner scanner, Random random, int min, int max) {
        int secretNumber = random.nextInt(max - min + 1) + min;
        int attempts = 0;
        boolean hasWon = false;
        
        System.out.println("\n=== Game Started ===");
        System.out.println("I'm thinking of a number between " + min + " and " + max);
        System.out.println("You have " + MAX_ATTEMPTS + " attempts to guess it.");
        
        while (attempts < MAX_ATTEMPTS && !hasWon) {
            System.out.println("\nAttempts remaining: " + (MAX_ATTEMPTS - attempts));
            System.out.print("Enter your guess: ");
            
            String input = scanner.nextLine().trim();
            
            // Validate input
            if (!isValidGuess(input, min, max)) {
                System.out.println("Invalid input! Please enter a number between " + min + " and " + max);
                continue;
            }
            
            int guess = Integer.parseInt(input);
            attempts++;
            
            // Process the guess
            if (guess == secretNumber) {
                hasWon = true;
                System.out.println("\n🎉 Congratulations! You guessed it!");
                System.out.println("The number was: " + secretNumber);
                System.out.println("Attempts taken: " + attempts);
                
                // Provide feedback based on performance
                provideFeedback(attempts, MAX_ATTEMPTS);
                
            } else if (guess < secretNumber) {
                System.out.println("Too low! Try a higher number.");
                provideHint(guess, secretNumber, min, max);
            } else {
                System.out.println("Too high! Try a lower number.");
                provideHint(guess, secretNumber, min, max);
            }
        }
        
        if (!hasWon) {
            System.out.println("\n😔 Game Over!");
            System.out.println("You've used all " + MAX_ATTEMPTS + " attempts.");
            System.out.println("The number was: " + secretNumber);
        }
        
        // Ask to play again
        askToPlayAgain(scanner, random);
    }
    
    /**
     * Play game with custom range
     */
    static void playCustomGame(Scanner scanner, Random random) {
        System.out.println("\n=== Custom Range Game ===");
        
        int min = getValidNumber(scanner, "Enter minimum number: ");
        int max = getValidNumber(scanner, "Enter maximum number: ");
        
        if (min >= max) {
            System.out.println("Maximum must be greater than minimum!");
            return;
        }
        
        if (max - min > 1000) {
            System.out.println("Range too large! Maximum range is 1000.");
            return;
        }
        
        playGame(scanner, random, min, max);
    }
    
    /**
     * Get valid number input from user
     */
    static int getValidNumber(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            
            try {
                int number = Integer.parseInt(input);
                return number;
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid number.");
            }
        }
    }
    
    /**
     * Validate user guess
     */
    static boolean isValidGuess(String input, int min, int max) {
        try {
            int guess = Integer.parseInt(input);
            return guess >= min && guess <= max;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    
    /**
     * Provide hint to the user
     */
    static void provideHint(int guess, int secret, int min, int max) {
        int range = max - min;
        int distance = Math.abs(guess - secret);
        double percentage = (double) distance / range * 100;
        
        if (percentage <= 10) {
            System.out.println("🔥 Very hot! You're very close!");
        } else if (percentage <= 25) {
            System.out.println("♨️ Warm! Getting closer!");
        } else if (percentage <= 50) {
            System.out.println("❄️ Cool. You're halfway there.");
        } else {
            System.out.println("❄️ Cold. You're far from the number.");
        }
    }
    
    /**
     * Provide feedback based on performance
     */
    static void provideFeedback(int attempts, int maxAttempts) {
        double performance = (double) (maxAttempts - attempts) / maxAttempts;
        
        if (attempts == 1) {
            System.out.println("🏆 Amazing! First try win!");
        } else if (attempts <= 3) {
            System.out.println("🌟 Excellent! Very quick win!");
        } else if (attempts <= 5) {
            System.out.println("👍 Good job! Quick win!");
        } else if (attempts <= 7) {
            System.out.println("👍 Not bad! Decent effort.");
        } else {
            System.out.println("💪 Keep practicing! You'll get better!");
        }
    }
    
    /**
     * Ask user if they want to play again
     */
    static void askToPlayAgain(Scanner scanner, Random random) {
        while (true) {
            System.out.print("\nWould you like to play again? (yes/no): ");
            String response = scanner.nextLine().trim().toLowerCase();
            
            if (response.equals("yes") || response.equals("y")) {
                System.out.println("Starting new game...");
                showGameMenu(scanner, random);
                return;
            } else if (response.equals("no") || response.equals("n")) {
                System.out.println("Thanks for playing!");
                return;
            } else {
                System.out.println("Please enter 'yes' or 'no'.");
            }
        }
    }
    
    /**
     * Demonstrate advanced game features
     */
    static void demonstrateAdvancedFeatures(Scanner scanner, Random random) {
        System.out.println("\n=== Advanced Features Demo ===");
        
        // Multiple rounds with score tracking
        int totalScore = 0;
        int roundsPlayed = 0;
        
        for (int round = 1; round <= 3; round++) {
            System.out.println("\n--- Round " + round + " ---");
            
            int secretNumber = random.nextInt(50) + 1;
            int attempts = 0;
            boolean won = false;
            
            while (attempts < 5 && !won) {
                System.out.print("Guess (1-50): ");
                int guess = scanner.nextInt();
                scanner.nextLine(); // Consume newline
                
                attempts++;
                
                if (guess == secretNumber) {
                    won = true;
                    int roundScore = Math.max(100 - (attempts * 20), 20);
                    totalScore += roundScore;
                    System.out.println("Correct! Round score: " + roundScore);
                } else if (guess < secretNumber) {
                    System.out.println("Too low!");
                } else {
                    System.out.println("Too high!");
                }
            }
            
            if (won) {
                System.out.println("Round " + round + " completed successfully!");
            } else {
                System.out.println("Round " + round + " failed. Number was: " + secretNumber);
            }
            
            roundsPlayed++;
        }
        
        System.out.println("\n=== Game Summary ===");
        System.out.println("Rounds played: " + roundsPlayed);
        System.out.println("Total score: " + totalScore);
        System.out.println("Average score per round: " + String.format("%.1f", (double) totalScore / roundsPlayed));
        
        // Performance rating
        double avgScore = (double) totalScore / roundsPlayed;
        if (avgScore >= 80) {
            System.out.println("🏆 Outstanding performance!");
        } else if (avgScore >= 60) {
            System.out.println("🌟 Good performance!");
        } else {
            System.out.println("📚 Keep practicing!");
        }
    }
    
    /**
     * Demonstrate different difficulty levels
     */
    static void demonstrateDifficultyLevels(Scanner scanner, Random random) {
        System.out.println("\n=== Difficulty Levels Demo ===");
        
        // Easy mode with hints
        System.out.println("\n--- Easy Mode ---");
        playWithHints(scanner, random, 1, 25, true);
        
        // Medium mode with limited hints
        System.out.println("\n--- Medium Mode ---");
        playWithHints(scanner, random, 1, 100, false);
        
        // Hard mode with no hints
        System.out.println("\n--- Hard Mode ---");
        playWithHints(scanner, random, 1, 200, false);
    }
    
    /**
     * Play game with optional hints
     */
    static void playWithHints(Scanner scanner, Random random, int min, int max, boolean showHints) {
        int secretNumber = random.nextInt(max - min + 1) + min;
        int attempts = 0;
        boolean hasWon = false;
        
        System.out.println("Range: " + min + "-" + max);
        if (showHints) {
            System.out.println("Hints: " + (showHints ? "Enabled" : "Disabled"));
        }
        
        while (attempts < 7 && !hasWon) {
            System.out.println("\nAttempt " + (attempts + 1) + "/7");
            
            if (showHints && attempts == 3) {
                System.out.println("💡 Hint: The number is " + 
                    (secretNumber % 2 == 0 ? "even" : "odd"));
            }
            
            if (showHints && attempts == 5) {
                System.out.println("💡 Hint: The number is in the range " +
                    ((secretNumber / 10) * 10) + "-" + (((secretNumber / 10) + 1) * 10));
            }
            
            System.out.print("Your guess: ");
            int guess = scanner.nextInt();
            scanner.nextLine();
            
            attempts++;
            
            if (guess == secretNumber) {
                hasWon = true;
                System.out.println("🎉 Correct! Number was " + secretNumber);
            } else if (guess < secretNumber) {
                System.out.println("Too low!");
            } else {
                System.out.println("Too high!");
            }
        }
        
        if (!hasWon) {
            System.out.println("Game over! Number was " + secretNumber);
        }
    }
    
    /**
     * Demonstrate special game modes
     */
    static void demonstrateSpecialModes(Scanner scanner, Random random) {
        System.out.println("\n=== Special Game Modes ===");
        
        // Time challenge mode
        System.out.println("\n--- Time Challenge Mode ---");
        playTimeChallenge(scanner, random);
        
        // Limited attempts mode
        System.out.println("\n--- Limited Attempts Mode ---");
        playLimitedAttempts(scanner, random);
        
        // Streaking the code mode
        System.out.println("\n--- Breaking the Code Mode ---");
        playBreakingTheCode(scanner, random);
    }
    
    /**
     * Time challenge mode
     */
    static void playTimeChallenge(Scanner scanner, Random random) {
        System.out.println("You have 30 seconds to guess the number!");
        
        int secretNumber = random.nextInt(100) + 1;
        long startTime = System.currentTimeMillis();
        boolean hasWon = false;
        
        while (System.currentTimeMillis() - startTime < 30000 && !hasWon) {
            System.out.println("Time remaining: " + 
                Math.max(0, 30 - (int)((System.currentTimeMillis() - startTime) / 1000)) + " seconds");
            System.out.print("Guess: ");
            
            int guess = scanner.nextInt();
            scanner.nextLine();
            
            if (guess == secretNumber) {
                hasWon = true;
                long timeTaken = System.currentTimeMillis() - startTime;
                System.out.println("🎉 Correct! Time taken: " + (timeTaken / 1000) + " seconds");
            } else {
                System.out.println("Try again...");
            }
        }
        
        if (!hasWon) {
            System.out.println("Time's up! Number was: " + secretNumber);
        }
    }
    
    /**
     * Limited attempts mode
     */
    static void playLimitedAttempts(Scanner scanner, Random random) {
        System.out.println("You have only 3 attempts!");
        
        int secretNumber = random.nextInt(50) + 1;
        boolean hasWon = false;
        
        for (int attempt = 1; attempt <= 3; attempt++) {
            System.out.println("Attempt " + attempt + "/3");
            System.out.print("Guess: ");
            
            int guess = scanner.nextInt();
            scanner.nextLine();
            
            if (guess == secretNumber) {
                hasWon = true;
                System.out.println("🎉 Perfect! You got it in " + attempt + " tries!");
                break;
            } else if (attempt < 3) {
                System.out.println((guess < secretNumber ? "Too low!" : "Too high!"));
            }
        }
        
        if (!hasWon) {
            System.out.println("No more attempts! Number was: " + secretNumber);
        }
    }
    
    /**
     * Breaking the code mode
     */
    static void playBreakingTheCode(Scanner scanner, Random random) {
        System.out.println("Find the pattern and guess the next number!");
        
        int[] sequence = {2, 4, 8, 16, 32};
        int nextNumber = sequence[sequence.length - 1] * 2;
        
        System.out.println("Sequence: " + java.util.Arrays.toString(sequence));
        System.out.print("Next number in sequence: ");
        
        int guess = scanner.nextInt();
        scanner.nextLine();
        
        if (guess == nextNumber) {
            System.out.println("🧠 Brilliant! You cracked the code!");
        } else {
            System.out.println("Not quite. The pattern was: multiply by 2");
            System.out.println("Next number was: " + nextNumber);
        }
    }
    
    /**
     * Demonstrate educational features
     */
    static void demonstrateEducationalFeatures(Scanner scanner, Random random) {
        System.out.println("\n=== Educational Features ===");
        
        // Number properties
        System.out.println("\n--- Number Properties ---");
        System.out.print("Enter a number to analyze: ");
        int number = scanner.nextInt();
        scanner.nextLine();
        
        analyzeNumber(number);
        
        // Range practice
        System.out.println("\n--- Range Practice ---");
        System.out.println("Guess numbers between 50 and 60:");
        
        int correctCount = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Guess " + (i + 1) + ": ");
            int guess = scanner.nextInt();
            scanner.nextLine();
            
            if (guess >= 50 && guess <= 60) {
                correctCount++;
                System.out.println("✓ Correct!");
            } else {
                System.out.println("✗ Out of range!");
            }
        }
        
        System.out.println("You got " + correctCount + " out of 5 correct!");
        
        // Pattern recognition
        System.out.println("\n--- Pattern Recognition ---");
        System.out.println("Complete the pattern: 1, 4, 9, 16, ?");
        
        int[] pattern = {1, 4, 9, 16, 25};
        System.out.print("Next number: ");
        int patternGuess = scanner.nextInt();
        scanner.nextLine();
        
        if (patternGuess == 25) {
            System.out.println("🎯 Perfect! You recognized the pattern (n²)!");
        } else {
            System.out.println("Not quite. The pattern was: n²");
            System.out.println("Next number was: 25");
        }
    }
    
    /**
     * Analyze number properties
     */
    static void analyzeNumber(int number) {
        System.out.println("Analyzing number: " + number);
        
        System.out.println("Properties:");
        System.out.println("  Even: " + (number % 2 == 0));
        System.out.println("  Prime: " + isPrime(number));
        System.out.println("  Perfect square: " + (Math.sqrt(number) % 1 == 0));
        System.out.println("  Factors: " + getFactors(number));
        System.out.println("  Binary: " + Integer.toBinaryString(number));
        System.out.println("  Hexadecimal: " + Integer.toHexString(number));
    }
    
    /**
     * Check if number is prime
     */
    static boolean isPrime(int n) {
        if (n <= 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;
        
        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }
        return true;
    }
    
    /**
     * Get factors of a number
     */
    static java.util.List<Integer> getFactors(int number) {
        java.util.List<Integer> factors = new java.util.ArrayList<>();
        
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors.add(i);
            }
        }
        
        return factors;
    }
}
