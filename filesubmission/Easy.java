public class Easy extends Game implements GameInterface{
    public Easy(){//function to initialise game and display initial information
        answer = getWord("Easy");
        createPlayer();

        displayStatus();
        //displays the word with no characters
        for (int i = 0; i < answer.length(); i++) {
            System.out.print("_ ");
        }
        System.out.println("\n");
    }

    //creates new player with 10 lives
    public void createPlayer() {
        player = new Player(10);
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
