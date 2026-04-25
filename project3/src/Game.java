public class Game {
    public Board board;
    private UserPlayer userPlayer;
    private CPUPlayer1 cpuPlayer1;
    private CPUPlayer2 cpuPlayer2;

    private int userScore;
    private int cpu1Score;
    private int cpu2Score;

    public Game(int rowCount, int colCount, int winningScore) {
        board = new Board(rowCount, colCount);
        userPlayer = new UserPlayer();
        cpuPlayer1 = new CPUPlayer1();
        cpuPlayer2 = new CPUPlayer2();
        userScore = 0;
        cpu1Score = 0;
        cpu2Score = 0;
    }

    public void play() {
        while (board.getSum() > 0) {
            // User turn
            for (int i = 0; i < 3; i++) {
                int[] userMove = userPlayer.makeMove(board);
                applyMove(userMove, 'U');
            }

            // CPU1 turn
            for (int i = 0; i < 3; i++) {
                int[] cpu1Move = cpuPlayer1.makeMove(board);
                applyMove(cpu1Move, '1');
            }

            // CPU2 turn
            for (int i = 0; i < 3; i++) {
                int[] cpu2Move = cpuPlayer2.makeMove(board);
                applyMove(cpu2Move, '2');
            }

            board.DisplayBoard();

            if (board.getSum() > 1000) {
                System.out.println("Game over!");
                break;
            }
        }
    }

    private void applyMove(int[] move, char playerSymbol) {
        int row = move[0];
        int col = move[1];

        if (isValidMove(row, col) && board.getBoard(row, col) == '*') {
            board.setBoard(row, col, playerSymbol);
            board.updateBoardData(); //board data is updated
            updateScore(playerSymbol, board.getValues(row, col)); // Update score
        }
    }

    private void updateScore(char playerSymbol, int score) {
        switch (playerSymbol) {
            case 'U':
                userScore += score;
                break;
            case '1':
                cpu1Score += score;
                break;
            case '2':
                cpu2Score += score;
                break;
        }
    }

    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < board.getRowCount() && col >= 0 && col < board.getColCount();
    }
}
