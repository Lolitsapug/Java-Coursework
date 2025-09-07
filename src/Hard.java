public class Hard extends Game implements GameInterface{
    public Hard(){ //function to initialise game and display initial information
        answer = getWord("Hard");
        createPlayer();

        displayStatus();
        //displays the word with no characters
        for (int i = 0; i < answer.length(); i++) {
            System.out.print("_ ");
        }
        System.out.println("\n"); // New line for clarity
    }

    @Override //creates new player with 6 lives
    public void createPlayer() {
        player = new Player(6);
    }


    //Functions to follow interface
    @Override
    public void playGame() {
        super.playGame(); // Uses the base Game class logic
    }
    public boolean isFinished() {
        return finished;
    }
    @Override
    public void displayStatus() {
        super.displayStatus();
    }
}
