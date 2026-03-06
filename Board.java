import java.util.ArrayList;
import java.util.Scanner;

public class Board {
    int[][] board;
    int[] zero = new int[2];
    Scanner scanner = new Scanner(System.in);

    public Board(int size) {
        board = new int[size][size];
        createBoard(size);
    }

    public void createBoard(int size) {
        ArrayList<Integer> numbers = new ArrayList<>();
        for (int i = 0; i < size * size; i++) {
            numbers.add(i);
        }
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                int randomNum = (int) (Math.random() * (numbers.size() - 1));
                board[row][col] = numbers.get(randomNum);
                if (numbers.get(randomNum) == 0) {
                    zero[0] = row;
                    zero[1] = col;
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

        // check if 0 is on an edge
        boolean topEdge = false;
        boolean bottomEdge = false;
        boolean leftEdge = false;
        boolean rightEdge = false;
        if (zero[0] == 0) {
            topEdge = true;
        } else if (zero[0] == board.length - 1) {
            bottomEdge = true;
        }
        if (zero[1] == 0) {
            leftEdge = true;
        } else if (zero[1] == board.length - 1) {
            rightEdge = true;
        }
        // if same row
        if (leftEdge) {
            // change j to 1 and put the add and sub out of parentheses
            if (row == zero[0] && (col == zero[1] + 1)) {
                return true;
            }
        } else if (rightEdge) {
            if (row == zero[0] && (col == zero[1] - 1)) {
                return true;
            }
        } else {
            if (row == zero[0] && ((col == zero[1] - 1) || (col == zero[1] + 1))) {
                return true;
            }
        }
        // if same col
        if (topEdge) {
            if (col == zero[1] && (row == zero[0] + 1)) {
                return true;
            }
        } else if (bottomEdge) {
            if (col == zero[1] && (row == zero[0] - 1)) {
                return true;
            }
        } else {
            if (col == zero[1] && ((row == zero[0] - 1) || (row == zero[0] + 1))) {
                return true;
            }
        }
        System.out.println("cant move tile there");
        return false;
    }

    public void slideTile(int[] location) {
        board[zero[0]][zero[1]] = board[location[0]][location[1]];
        board[location[0]][location[1]] = 0;
        zero[0] = location[0];
        zero[1] = location[1];
        printBoard();
    }

    public boolean checkIfSolved() {
        int count = 1;
        for (int row = 0; row < board.length; row++) {
            for (int col = 0; col < board[0].length; col++) {
                if (!(row == board.length - 1 && col == board[0].length - 1) && !(board[row][col] == count)) {
                    return false;
                }
                count++;
            }
        }

        return true;
    }

    public static int[] findStats(ArrayList<Integer> paramTotalMoves, int gamesPlayed){
        int totalMoves = 0;
        for(int i = 0; i<paramTotalMoves.size(); i++){
            totalMoves += paramTotalMoves.get(i);
        }
        int avg = totalMoves/gamesPlayed;
        int[] stats = {totalMoves, avg};
        return stats;
    }

}
