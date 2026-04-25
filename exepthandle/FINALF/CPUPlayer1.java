public class CPUPlayer1 {
    private int movesLeft;

    public CPUPlayer1() {
        movesLeft = 3;
    }

    // CPU1 math to randomize the spaces chosen
    public int[] makeMove(Board board) {
        if (movesLeft > 0) {
            int row, col;
            do {
                row = (int) (Math.random() * board.getRowCount());
                col = (int) (Math.random() * board.getColCount());
            }

            while (board.getBoard(row, col) != '*');

            movesLeft--;


            return new int[]{row, col};
        }
        return new int[]{-1, -1}; // Case for no available spaces
    }
}
