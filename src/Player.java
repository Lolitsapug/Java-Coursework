import java.util.ArrayList;

import java.io.Console;

public class Player {
    Console console = System.console();
    public ArrayList<Character> letters;
    public int attempts;

    public Player(int attempts){
        this.attempts = attempts;
        letters = new ArrayList<Character>();
    }

    public char guess() {
       //System.out.println("Current Guessed Letters: " + letters);
        //System.out.println("Attempts: " + attempts);

        char ch;
        String guess = null;
        //takes console input until a letter not in guessed
        while (true) {
            guess = console.readLine("Enter a letter: ").toLowerCase();

            //input empty
            if (guess.isEmpty()) {
                //System.out.println("Enter a letter");
                continue;
            }
            ch = guess.charAt(0); //if multiple letters inputted only takes 1st character

            //alphabet check
            if (!Character.isLetter(ch)) {
                System.out.println("Enter a valid alphabet letter");
                continue;
            }
            //already guessed
            if (letters.contains(ch)) {
                System.out.println("Already guessed letter");
                continue;
            }
            break; //valid input ends loop
        }
        letters.add(ch);
        return ch;
    }

    public ArrayList<Character> getLetters(){ //return list of letters
        return letters;
    }

    public int getAttempts(){ //returns attempts left
        return attempts;
    }

    public void removeAttempt(){ //removes attempy
        attempts--;
    }
}
