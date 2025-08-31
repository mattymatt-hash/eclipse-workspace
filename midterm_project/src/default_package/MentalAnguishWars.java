package default_package;

/**  
* Matthew Stevens - Mastevens4@dmacc.edu 
* CIS171 <yourCRN>
* Jun 21, 2025  
*/
import java.util.Scanner;
import java.util.Map;
import java.util.HashMap;

public class MentalAnguishWars {

	  // Constants 
    private static final int MIN_PLAYERS = 2;
    private static final int MAX_PLAYERS = 3;
    private static final int MAX_GUESS_NUMBER = 20;
    private static final double ANSWER_TOLERANCE = 0.01;  //floating point comparison

	public static void main(String[] args) {
	    Scanner scanner = new Scanner(System.in);
	    boolean playAgain;

	    System.out.println(" Welcome to Mental Anguish Wars ");

	    do {
	        Map<String, Integer> playerScores = new HashMap<>();
	     // Prompt for number of players
	        System.out.print("Enter the number of players (2 or 3): ");
	        int numPlayers = scanner.nextInt();
	        scanner.nextLine(); // consume newline

	        // Validate number of players
	        while (numPlayers < 2 || numPlayers > 3) {
	            System.out.print("Invalid input. Please enter 2 or 3 players: ");
	            numPlayers = scanner.nextInt();
	            scanner.nextLine();
	        }

	        // Get player names and run the quiz for each
	        for (int i = 1; i <= numPlayers; i++) {
	            System.out.print("Enter name for Player " + i + ": ");
	            String playerName = scanner.nextLine().trim();
	            int score = giveQuizForPlayer(playerName, scanner);
	            playerScores.put(playerName, score);
	        }

	        // Show winner
	        String winner = getWinner(playerScores);
	        System.out.println("\n🏆 The winner is: " + winner + "!");

	        // Show final scores
	        System.out.println("📊 Final Scores:");
	        for (String name : playerScores.keySet()) {
	            System.out.println(name + ": " + playerScores.get(name) + " points");
	        }

	        // Ask if players want to play again
	        System.out.print("\nWould you like to play another round? Type (yes/hit any key key to exit): ");
	        String response = scanner.nextLine().trim().toLowerCase();
	        playAgain = response.equals("yes") || response.equals("y");

	    } while (playAgain);

	    System.out.println("\nThanks for playing Mental Anguish Wars. Goodbye!");
	    scanner.close();
	}
	 

    // ---- QUIZ LOGIC ----
    public static int giveQuizForPlayer(String playerName, Scanner scanner) {
        int score = 0;

        System.out.println("\n----- " + playerName + "'s Turn -----");

     // Question 1 - Random number guessing
        int secretNumber = (int)(Math.random() * 20) + 1;
        System.out.print("Question 1: What number between 1 and 20 am I thinking of? ");

        int guess;
        while (true) {
            if (scanner.hasNextInt()) {
                guess = scanner.nextInt();
                scanner.nextLine(); // consume newline
                if (guess >= 1 && guess <= 20) {
                    break;
                } else {
                    System.out.print("Please enter a number between 1 and 20: ");
                }
            } else {
                System.out.print("Please enter a valid integer: ");
                scanner.next(); // discard invalid input
            }
        }

        if (guess == secretNumber) {
            System.out.println("Correct! The number was " + secretNumber);
            score += 1;
        } else {
            System.out.println("Wrong! The correct number was " + secretNumber);
        }

        // Question 2 - Rectangle Area
        System.out.print("Enter a random number of your choice: ");
        double length = getPositiveDouble(scanner);
        System.out.print("Enter a second random number of your choice: ");
        double width = getPositiveDouble(scanner);

        double userRectArea = getPositiveDoubleFromUser(scanner, "If the first number was the length of a rectangle and the second number was the width of a rectangle....What is the area of the rectangle? ");
        double actualRectArea = rectangleArea(length, width);

        if (Math.abs(userRectArea - actualRectArea) < 0.01) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.printf("Wrong. Correct area is %.2f\n", actualRectArea);
        }

        // Question 3 - Circle Area
        System.out.print("please enter another random number of your choice: ");
        double radius = getPositiveDouble(scanner);
        double userCircleArea = getPositiveDoubleFromUser(scanner, "if that number was the radius of a circle then What would the area of the circle be? ");
        double actualCircleArea = circleArea(radius);

        if (Math.abs(userCircleArea - actualCircleArea) < 0.01) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.printf("Wrong. Correct area is %.2f\n", actualCircleArea);
        }

        // Question 4 - Triangle Area
        System.out.print("please give me another random number: ");
        double base = getPositiveDouble(scanner);
        System.out.print("and a second random number as well: ");
        double height = getPositiveDouble(scanner);

        double userTriangleArea = getPositiveDoubleFromUser(scanner, "If the first number is the base of a triangle and the second number is the height of that triangle.....What is the area of the triangle? ");
        double actualTriangleArea = triangleArea(base, height);

        if (Math.abs(userTriangleArea - actualTriangleArea) < 0.01) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.printf("Wrong. Correct area is %.2f\n", actualTriangleArea);
        }

        // Question 5 - Another general knowledge
        System.out.print("Question 5: What car brand does elon musk own'? ");
        String answer5 = scanner.nextLine();
        if (evaluateAnswer(answer5, "Tesla")) {
            System.out.println("Correct!");
            score += 1;
        } else {
            System.out.println("Wrong. The correct answer is Tesla.");
        }

        // BONUS QUESTION - Worth 2 points
        System.out.print("Bonus: What programming language is this game written in? (J for Java, C for C#, P for Python): ");
        char bonusAnswer = scanner.nextLine().trim().toUpperCase().charAt(0);

        if (bonusAnswer == 'J' || bonusAnswer == 'C' || bonusAnswer == 'P') {
            System.out.println("Correct! +2 bonus points!");
            score += 2;
        } else {
            System.out.println("Wrong. The correct answers are J, C, or P.");
        }

        // Odd or Even score feedback using modulus operator
        System.out.println(playerName + "'s quiz is over! Score: " + score);
                                                                                      // Add odd/even feedback here:
        if (score % 2 == 0) {                                                        //modulus
            System.out.println("Your score is even!");
        } else {
            System.out.println("Your score is odd!");
        }

        return score;
    }

    

   
    
    // ---- AREA METHODS ----
    // Calculates  area of a rectangle. 
    public static double rectangleArea(double length, double width) {
        return length * width;
    }
    // Calculates  area of a circle. 
    public static double circleArea(double radius) {
        return Math.PI * radius * radius;
    }
    // Calculates area of a triangle. 
    public static double triangleArea(double base, double height) {
        return 0.5 * base * height;
    }

    // ---- HELPERS ----
   
    public static boolean evaluateAnswer(String userInput, String correctAnswer) {
        return userInput.trim().equalsIgnoreCase(correctAnswer.trim());
    }
    
     // Prompts the user for a positive double input, validates input.
     
    public static double getPositiveDouble(Scanner scanner) {
        double value;
        do {
            while (!scanner.hasNextDouble()) {
                System.out.print("Please enter a valid number: ");
                scanner.next();// discard invalid input
            }
            value = scanner.nextDouble();
            scanner.nextLine(); // consume newline
            if (value <= 0) {
                System.out.print("Enter a positive number: ");
            }
        } while (value <= 0);
        return value;
    }
   
    // Prompts user and returns a positive double input.
     
    public static double getPositiveDoubleFromUser(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return getPositiveDouble(scanner);
    }
    
     // Determines player with the highest score.
     
    public static String getWinner(Map<String, Integer> scores) {
        String topPlayer = "";
        int highScore = Integer.MIN_VALUE;

        for (Map.Entry<String, Integer> entry : scores.entrySet()) {
            if (entry.getValue() > highScore) {
                highScore = entry.getValue();
                topPlayer = entry.getKey();
            }
        }

        return topPlayer;
    }
}