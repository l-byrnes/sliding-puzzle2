import java.util.ArrayList;
import java.util.Scanner;

public class SlidingPuzzle {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean stillPlaying = true;
        ArrayList<Integer> allGamesMove = new ArrayList<>();
        int gamesPlayed = 0;


        while(stillPlaying){
            gamesPlayed++;
            System.out.print("Enter the board size you want: ");
            int boardSize = scanner.nextInt();
            Board myBoard = new Board(boardSize);
            int moves = 0;

            while (!myBoard.checkIfSolved()) {
                int[] requestedLocation = myBoard.getNextLocation();
                if (myBoard.checkIfMovable(requestedLocation)) {
                    myBoard.slideTile(requestedLocation);
                    moves++;
                } else {
                    System.out.println("Please select a number next to 0");
                }
            }
            allGamesMove.add(moves);
            System.out.println("You have won in " + moves + " moves!");
            System.out.println("Would you like to play again? (type only y or n)");
            scanner.nextLine();
            String scannerOutput = scanner.nextLine();
            if (scannerOutput.equals("n")){
                stillPlaying = false;
            } else if (!(scannerOutput.equals("y"))){
                System.out.println("Please only type y or n, last chance or the game will fully end");
                if (scanner.nextLine().equals("n")){
                    stillPlaying = false;
                }
            }
        }
        int[] stats = Board.findStats(allGamesMove, gamesPlayed);

        System.out.println("Thank you for playing, you played " + stats[0] + " total moves, and had a game average of " + stats[1] + " moves per game!");
        scanner.close();
    }
}

