public class Main {
    public static void main(String[] args) {
        int rowCount = 7;
        int colCount = 7;

        Game game = new Game(rowCount, colCount);


        game.board.DisplayBoard();
        game.play();
    }
}
