public class CPUPlayer1 {
    private int movesLeft;

    public CPUPlayer1() {
        movesLeft = 3;// Initialize
    }
    public int[] makeMove(Board board) {
        if (movesLeft > 0) { // Check for remaining
            int row, col;
            do {                // Generate random row and column
                row = (int) (Math.random() * board.getRowCount());
                col = (int) (Math.random() * board.getColCount());
            }

            while (board.getBoard(row, col) != '*');// Repeats

            // Decreases movesLeft after making a move
            movesLeft--;


            return new int[]{row, col};
        }
        return new int[]{-1, -1};// Return if no moves left
    }
}