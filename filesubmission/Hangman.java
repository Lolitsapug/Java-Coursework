import java.io.Console;

public class Hangman {
    Console console = System.console();

    public Game currentGame;

    public static void main(String[] args) {
        Hangman hangman = new Hangman(); //creates new hangman object
        hangman.startGame(); //starts game
    }

    public void startGame(){
        String difficulty = ""; //gets input for difficulty
        while (!difficulty.equals("easy") && !difficulty.equals("medium") && !difficulty.equals("hard")) {
            System.out.println("Enter Game difficulty");
            difficulty = console.readLine("Easy, Medium, Hard: ").toLowerCase();

            switch (difficulty) { //creates the game object
                case "easy" -> currentGame = new Easy();
                case "medium" -> currentGame = new Medium();
                case "hard" -> currentGame = new Hard();
            }
        }
        gameLoop(); //starts the game loop
    }

    public void gameLoop(){
        while (!currentGame.finished){ //loops until game is finished
            currentGame.playGame();
        }
        System.out.println("\nGame Finished");
    }
}
