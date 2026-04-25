import java.util.Scanner;
public class game {
    // Private to encapsulate game
    private int[][] board; //the game board
    private int size; // Size of the board
    private int moves; // Number of moves made

    //initialize the game
    public game(int size) {
        this.size = size;
        this.board = new int[size][size];
        this.moves = 0;
        startBoard();
    }

    // Method for the board with numbers from 1 to 9
    private void startBoard() {
        int num = 1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                board[i][j] = num++; // numbers from 1 to 9
            }
        }
    }

    // Method to display the game board
    private void displayBoard() {
        System.out.println("Current Board:");
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                System.out.print(board[i][j] + "\t");
            }
            System.out.println();
        }
    }

    // Method to swap two numbers
    public void swapNumbers(int num1, int num2) {
        int[] coords1 = findNumber(num1); // coordinates of num1
        int[] coords2 = findNumber(num2); // coordinates of num2

        // Swap the numbers
        int temp = board[coords1[0]][coords1[1]];
        board[coords1[0]][coords1[1]] = board[coords2[0]][coords2[1]];
        board[coords2[0]][coords2[1]] = temp;
        moves++; // moves count after each swap ++
    }


    // Method to find the coordinates of a number on the board
    private int[] findNumber(int num) {
        int[] coords = new int[2];
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] == num) {
                    coords[0] = i;
                    coords[1] = j;
                    return coords;
                }
            }
        }
        return coords;
    }

    //check if the board is sorted
    private boolean sorted() {
        int num = 1;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (board[i][j] != num++)
                    return false;
            }
        }
        return true;
    }

    // Method to start and play the game
    public void play() {
        Scanner scanner = new Scanner(System.in);
        do {
            displayBoard();
            System.out.println("Enter a digit to move: ");
            int num1 = scanner.nextInt();
            System.out.println("Enter another digit to swap with: ");
            int num2 = scanner.nextInt();
            swapNumbers(num1, num2); // Call swapNumbers
        } while (!sorted()); // Continue playing
        displayBoard(); // Display the final sorted board
        System.out.println("Congratulations! You sorted all numbers in " + moves + " moves.");
        scanner.close();
    }

}