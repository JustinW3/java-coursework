import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int rowCount = 10;
        int colCount = 10;

        int winningScore = 100;
        Game game = new Game(rowCount, colCount, winningScore);

        game.board.DisplayBoard();

        game.play();

        scanner.close();
    }
}