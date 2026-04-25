import java.util.ArrayList;
import java.util.List;

public class Game {
    public Board board;
    private UserPlayer userPlayer;
    private CPUPlayer1 cpuPlayer1;
    private CPUPlayer2 cpuPlayer2;

    private List<int[]> moves; // Store moves

    private int userScore;
    private int cpu1Score;
    private int cpu2Score;

    public Game(int rowCount, int colCount) {
        board = new Board(rowCount, colCount);
        userPlayer = new UserPlayer();
        cpuPlayer1 = new CPUPlayer1();
        cpuPlayer2 = new CPUPlayer2();
        moves = new ArrayList<>();
        userScore = 0;
        cpu1Score = 0;
        cpu2Score = 0;
    }

    public void play() {
        while (board.getSum() > 0) {
            // User turn
            for (int i = 0; i < 3; i++) {
                int[] userMove = userPlayer.makeMove(board);
                moves.add(userMove);
            }
            applyMoves(moves, 'U');
            moves.clear();

            // CPU1 turn
            for (int i = 0; i < 3; i++) {
                int[] cpu1Move = cpuPlayer1.makeMove(board);
                moves.add(cpu1Move);
            }
            applyMoves(moves, '1');
            moves.clear();

            // CPU2 turn
            for (int i = 0; i < 3; i++) {
                int[] cpu2Move = cpuPlayer2.makeMove(board);
                moves.add(cpu2Move);
            }
            applyMoves(moves, '2');
            moves.clear();

            // Apply moves and display the board after each player move
            board.DisplayBoard();

            // Check if any player has won
            //Somewhere in the logic my sum got confused with the score, Didnt really plan for this and is unfinished
            if (board.getSum() > 1000) {
                System.out.println("Game over!");
                break;
            }


            // Clear the moves list for the next iteration
            moves.clear();
        }
    }




    public void applyMoves(List<int[]> moves, char playerSymbol) {
        for (int[] move : moves) {
            int row = move[0];
            int col = move[1];

            if (isValidMove(row, col) && board.getBoard(row, col) == '*') {
                board.setBoard(row, col, playerSymbol); // Set the player symbol on the board for the scores
                board.updateBoardData();
            }
        }

        board.updateTotalScore(); // Update the individual player scores
        System.out.println(playerSymbol + "'s Score: " + getScoreForPlayer(playerSymbol)); // Display the updated score
    }



    //I added this to push the score to the player
    private int getScoreForPlayer(char playerSymbol) {
        switch (playerSymbol) {
            case 'U':
                return board.getUserScore();
            case '1':
                return board.getCpu1Score();
            case '2':
                return board.getCpu2Score();
            default:
                return 0;
        }
    }

    // Added to help ensure a correct move.
    private boolean isValidMove(int row, int col) {
        return row >= 0 && row < board.getRowCount() && col >= 0 && col < board.getColCount();
    }

}
