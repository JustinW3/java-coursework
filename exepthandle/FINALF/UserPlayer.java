import java.util.Scanner;


public class UserPlayer {
    private Scanner scanner;

    public UserPlayer() {
        scanner = new Scanner(System.in);
    }

    public int[] makeMove(Board board) {
        int row, col;
        do {
            System.out.println("Enter a row and column (space-separated): ");
            row = scanner.nextInt() - 1;  // Adjust for zero base index
            col = scanner.nextInt() - 1;

        }

        while (!isValidMove(row, col, board));

        return new int[]{row, col};
    }

    private boolean isValidMove(int row, int col, Board board) {
        return row >= 0 && row < board.getRowCount() &&
                col >= 0 && col < board.getColCount() &&
                board.getBoard(row, col) == '*';
    }
}
