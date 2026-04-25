public class CPUPlayer2 {
    public int[] makeMove(Board board) {
        int[] selectedSpace = new int[]{-1, -1};

        for (int row = 0; row < board.getRowCount(); row++) {
            for (int col = 0; col < board.getColCount(); col++) {
                if (board.getBoard(row, col) == '*') {
                    selectedSpace[0] = row;
                    selectedSpace[1] = col;
                    return selectedSpace;
                }
            }
        }

        return selectedSpace;
    }
}
