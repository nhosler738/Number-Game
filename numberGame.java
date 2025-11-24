import java.util.Random;
import java.util.Scanner;

public class numberGame {

    private int chosenNumber;
    private int playerGuesses;
    public static void main(String[] args) {

        numberGame game = new numberGame();
        Scanner sc = new Scanner(System.in);
        System.out.println("Press any key to start");
        sc.nextLine();

        game.gameLoop();

      

        sc.close();


    }

    public void gameLoop() {
        boolean isCorrect = false;
        Scanner sc = new Scanner(System.in);
        while (playerGuesses < 6) {
            System.out.println("Enter a number: ");
            int guess = sc.nextInt();
            isCorrect = guessNumber(guess);
            if(isCorrect) {
                System.out.println("You win!");
                return;
            }
        }

        System.out.println("You lose");
    }
    

    public numberGame() {   
        this.chosenNumber = genRandomNum();
        this.playerGuesses = 0;
    }

    public boolean guessNumber(int guess) {
        
        if (guess > 100 || guess < 0) {
            System.out.println("Guess out of bounds: 0-100 range");
            return false;
        }

        if (guess > chosenNumber) {
            System.out.println("To high");
            updatePlayerGuesses();
            return false;
        } else if (guess < chosenNumber) {
            System.out.println("To low");
            updatePlayerGuesses();
            return false;
        } else {
            System.out.println("You guessed the number!");
            System.out.println("Number: " + chosenNumber);
            return true;
        }


    }

    public int genRandomNum() {
        return new Random().nextInt(100);
    }

    public void updatePlayerGuesses() {
        this.playerGuesses++;
    }

    
}