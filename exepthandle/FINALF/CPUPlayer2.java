public class CPUPlayer2 {
    public int[] makeMove(Board board) {
        int selections = 0;

        while (selections < 1) {

            int closestRow = -1;
            int closestCol = -1;
            int closestDistance = Integer.MAX_VALUE;

            // Math to choose the closest available spot for CPU2

            for (int row = 0; row < board.getRowCount(); row++) {
                for (int col = 0; col < board.getColCount(); col++) {
                    if (board.getBoard(row, col) == '*') {
                        int distance = calculateDistance(row, col);
                        if (distance < closestDistance) {
                            closestRow = row;
                            closestCol = col;
                            closestDistance = distance;
                        }
                    }
                }
            }

            if (closestRow != -1 && closestCol != -1) {
                board.setBoard(closestRow, closestCol, '2');  // Mark the position as selected by CPU2
                selections++;
            } else {
                break;  // No available spaces, exit the loop
            }
        }

        return new int[]{-1, -1}; // No need to return a move, as CPU2 is updating the board directly
    }

    private int calculateDistance(int row, int col) {
        return row + col;
    }

}
