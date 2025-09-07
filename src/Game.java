
import java.io.*;
import java.util.*;
import java.util.ArrayList;
import java.nio.file.*;

public abstract class Game{
    public String answer;
    public Boolean finished = false;
    public Player player;

    public boolean getAnswer(ArrayList<Character> guessedLetters) {
        boolean correct = true; //used to check if an incorrect letter appears
        for (char letter : answer.toCharArray()) { //loops through letters in answer
            if (guessedLetters.contains(letter)) { //checks if the letter is in the guessed letters
                System.out.print(letter);
                System.out.print(" ");
            } else {
                correct = false; //letter not in guessed so must not be correct
                System.out.print("_ ");
            }
        }
        System.out.println();
        System.out.println();
        return correct; //returns true if no letter of word is not in guessed letters
    }

    public String getWord(String difficulty) { //Gets a random word from words.txt with difficulty
        List<String> Words = new ArrayList<>();

        //reads all lines from words.txt
        try (BufferedReader reader = Files.newBufferedReader(Paths.get("words.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(" ");
                //splits lines into 2 section. word, difficulty
                if (parts.length == 2 && difficulty.equalsIgnoreCase(parts[1])) {
                    //only adds words with the selected difficulty
                    Words.add(parts[0]);
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "table"; //if error returns default word
        }

        if (Words.isEmpty()) {
            return "empty"; // No hard words found
        }

        Random random = new Random();
        return Words.get(random.nextInt(Words.size())).toLowerCase();
    }

    public void playGame(){ //gameplay logic
        if (!finished){
            displayStatus();
            char guessLetter = player.guess(); //retrieves letter that player has guessed

            if (answer.indexOf(guessLetter) != -1) {
                System.out.println("Correct!"); //if letter in word correct
            } else {
                player.removeAttempt(); //if letter not in words remove 1 life
                System.out.println("Incorrect!");
            }

            ArrayList<Character> guessed = player.getLetters(); //retrieves all guessed letters
            if (getAnswer(guessed)){ //checks if all letters have been guessed correctly
                System.out.println("Congratulations! You won!"); //if
                System.out.println("Attempts Left " + player.getAttempts());
                finished = true;
            } else {
                if (player.getAttempts() == 0){ //player ran out of attempts. prints correct answer
                    System.out.println("You lose!");
                    System.out.println("Correct word was " + answer);
                    finished = true;
                }
            }
        }
    }

    public void displayStatus() { //displays player lives left and guessed letters
        System.out.println("Attempts Left: " + player.getAttempts());
        System.out.println("Guessed Letters: " + player.getLetters());
    }
}
