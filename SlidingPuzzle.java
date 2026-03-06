import java.util.Arrays;
import java.util.Scanner;


public class SlidingPuzzle{
    public static void main(String[] args) {
        System.out.println("hello");
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the board size you want: ");
        int boardSize = scanner.nextInt();
        Board myBoard = new Board(boardSize);

        int[] requestedLocation = myBoard.getNextLocation();
        if(myBoard.checkIfMovable(requestedLocation)){
            //slide tile
        } else {
            System.out.println("Please select a number next to 0");
        }




    }
}