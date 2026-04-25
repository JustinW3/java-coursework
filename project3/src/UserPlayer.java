import java.util.InputMismatchException;
import java.util.Scanner;

public class UserPlayer {
    private Scanner scanner;

    public UserPlayer() {
        scanner = new Scanner(System.in);
    }

    public int[] makeMove(Board board) {
        int row, col;
        boolean validInput = false;
        do {
            try {
                System.out.println("Enter a row and column (Sperate with space): ");
                row = scanner.nextInt() - 1;
                col = scanner.nextInt() - 1;

                if (row < 0 || row >= board.getRowCount() || col < 0 || col >= board.getColCount()) {
                    System.out.println("Invalid input");
                } else if (board.getBoard(row, col) != '*') {
                    System.out.println("Already Used");
                } else {
                    validInput = true;
                    return new int[]{row, col};
                }
            } catch (InputMismatchException e) {
                System.out.println("Please enter valid integers.");
                scanner.nextLine();// space
            }
        } while (!validInput);
        return null;
    }
}

