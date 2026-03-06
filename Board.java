import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

public class Board {
    int[][] board;
    ArrayList<Integer> zero = new ArrayList<>(2);
    Scanner scanner = new Scanner(System.in);

    public Board(int size) {
        board = new int[size][size];
        createBoard(size);
    }

    public void createBoard(int size) {
        int count = 0;
        // create arraylist
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < size * size; i++) {
            numbers.add(i);
        }
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                int randomNum = (int) (Math.random() * (numbers.size() - 1));
                board[row][col] = numbers.get(randomNum);
                if (numbers.get(randomNum) == 0) {
                    zero.set(0, row);
                    zero.set(1, col);
                }
                numbers.remove(randomNum);
            }
        }
        printBoard();
    }

    public void printBoard() {
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                System.out.print(board[row][col] + " ");
            }
            System.out.println("");
        }
    }

    public int[] getNextLocation() {
        // scanners to get the next line for row and col
        System.out.println("Enter the row of the tile you would like to swap (count begins at 0): ");
        int row = scanner.nextInt();
        System.out.println("Enter the column of the tile you would like to swap (count begins at 0): ");
        int col = scanner.nextInt();
        return new int[] { row, col };
    }

    public boolean checkIfMovable(int[] location) {
        int row = location[0];
        int col = location[1];
        // check where 0 is

        // ArrayList<Integer> locOfZero = new ArrayList<>();
        // for (int i = 0; i < board.length; i++) {
        //     for (int j = 0; j < board[i].length; j++) {
        //         if (board[i][j] == 0) {
        //             locOfZero.add(i);
        //             locOfZero.add(j);
        //             break;
        //         }
        //     }
        // }

        // check if 0 is on an edge
        boolean topEdge = false;
        boolean bottomEdge = false;
        boolean leftEdge = false;
        boolean rightEdge = false;
        if (zero.get(0) == 0) {
            System.out.println("top edge");
            topEdge = true;
        } else if (zero.get(0) == board.length - 1) {
            System.out.println("bottom edge");
            bottomEdge = true;
        }
        if (zero.get(1) == 0) {
            System.out.println("left edge");
            leftEdge = true;
        } else if (zero.get(1) == board.length - 1) {
            System.out.println("right edge");
            rightEdge = true;
        }
        // if same row
        if (leftEdge) {
            // change j to 1 and put the add and sub out of parentheses
            if (row == zero.get(0) && (col == zero.get(1) + 1)) {
                System.out.println("returing true 1");
                return true;
            }
        } else if (rightEdge) {
            if (row == zero.get(0) && (col == zero.get(1) - 1)) {
                System.out.println("returing true 2");
                return true;
            }
        } else {
            if (row == zero.get(0) && ((col == zero.get(1) - 1) || (col == zero.get(1) + 1))) {
                System.out.println("returing true 3");
                return true;
            }
        }
        // if same col
        if (topEdge) {
            if (col == zero.get(1) && (row == zero.get(0) + 1)) {
                System.out.println("returing true 4");
                return true;
            }
        } else if (bottomEdge) {
            if (col == zero.get(1) && (row == zero.get(0) - 1)) {
                System.out.println("returing true 5");
                return true;
            }
        } else {
            if (col == zero.get(1) && ((row == zero.get(0) - 1) || (row == zero.get(0) + 1))) {
                System.out.println("returing true 6");
                return true;
            }
        }
        System.out.println("cant move tile there");
        return false;

    }

    public void slideTile() {
        // loc of 0 to temp
        // loc of int to 0
        // loc of temp to int
        
    }

}
