public class Main {

    public static void main(String[] args) {

        // Declare row/column counts
        int rowCount = 7;
        int colCount = 7;

        // Create Board object
        Board board = new Board(rowCount,colCount);

        // Display Game Board
        board.DisplayBoard();

        //Display Value Board
        board.DisplayValueBoard();
    }

}
