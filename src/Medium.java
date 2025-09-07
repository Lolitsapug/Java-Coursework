public class Medium extends Game implements GameInterface{
    public Medium(){//function to initialise game and display initial information
        answer = getWord("Medium");
        createPlayer();

        displayStatus();
        //displays the word with no characters
        for (int i = 0; i < answer.length(); i++) {
            System.out.print("_ ");
        }
        System.out.println("\n"); // New line for clarity
    }

    @Override //creates new player with 8 lives
    public void createPlayer() {
        player = new Player(8);
    }

    //Functions to follow interface
    //from game.java
    @Override
    public void playGame() {
        super.playGame();
    }
    public boolean isFinished() {
        return finished;
    }
    @Override
    public void displayStatus() {
        super.displayStatus();
    }
}
