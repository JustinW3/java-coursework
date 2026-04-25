
public class Board {

    /**
     * 2D Array for the Display Board
     */
    char [][] board;

    /**
     * 2D Array for Value Board
     */
    int  [][] values;

    /**
     * Sum of remaining spaces
     */
    private int sum;

    /**
     * Max value remaining on the board
     */
    private int spacesRemaining;

    /**
     * Count for spaces remaining
     */
    private int highValue;

    /**
     * Number of rows on boards
     */
    private int rowCount;

    /**
     * Number of columns on boards
     */
    private int colCount;

    private int userScore;
    private int cpu1Score;
    private int cpu2Score;



    Board(int rows, int cols) {
        board = new char[rows][cols];
        values = new int[rows][cols];
        sum = 0;
        spacesRemaining = rows * cols;
        highValue = 0;
        rowCount = rows;
        colCount = cols;

        userScore = 0; // Initialize user score
        cpu1Score = 0; // Initialize CPU1 score
        cpu2Score = 0; // Initialize CPU2 score

        // Initialize rows and columns
        InitBoards();
    }



    public void InitBoards() {
        sum = 0;  // Initialize sum before calculating the value
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                board[row][col] = '*';
                values[row][col] = (int) (Math.random() * 9) + 1; // Generate random numbers between 1 and 9
                sum += values[row][col];  // Add the generated value to the sum
            }
        }
    }





    public void updateBoardData() {
        sum = 0;
        highValue = 0;
        int maxSum = 0;  // New variable for maximum possible sum

        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (board[row][col] != '*') {
                    sum += values[row][col];
                    if (values[row][col] > highValue) {
                        highValue = values[row][col];
                    }
                }
                maxSum += values[row][col];
            }
        }

        sum = maxSum - sumCapturedSpaces();
        spacesRemaining = rowCount * colCount - countCapturedSpaces();
    }
    private int sumCapturedSpaces() {
        int capturedSpacesSum = 0;
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (board[row][col] != '*') {
                    capturedSpacesSum += values[row][col];
                }
            }
        }
        return capturedSpacesSum;
    }

    private int countCapturedSpaces() {
        int capturedSpaces = 0;
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (board[row][col] != '*') {
                    capturedSpaces++;
                }
            }
        }
        return capturedSpaces;
    }


    public void DisplayBoard() {
        updateBoardData();
        System.out.println();
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (board[row][col] == '*') {
                    System.out.print("*\t");
                }

                else {
                    System.out.print(values[row][col] + "\t");
                }
            }
            System.out.println();
        }
        System.out.println();
        DisplayBoardData();
        System.out.println();
    }



    public void DisplayBoardData()
    {
        System.out.println("Sum Remaining: \t\t\t\t" + sum);
        System.out.println("Spaces Remaining: \t\t\t" + spacesRemaining);
        System.out.println("High Value Remaining: \t\t" + highValue);
        System.out.println("User Score: " + userScore);
        System.out.println("CPU Score: " + cpu1Score);
        System.out.println("CPU2 Score: " + cpu2Score);



    }

    public void updateTotalScore() {
        for (int row = 0; row < rowCount; row++) {
            for (int col = 0; col < colCount; col++) {
                if (board[row][col] != '*') {
                    if (board[row][col] == 'U') {
                        userScore += values[row][col];
                    } else if (board[row][col] == '1') {
                        cpu1Score += values[row][col];
                    } else if (board[row][col] == '2') {
                        cpu2Score += values[row][col];
                    }
                }
            }
        }
    }



    /**
     * Accessors / Mutators
     */
    public char getBoard(int row, int col) {
        return board[row][col];
    }

    public void setBoard(int row, int col, int value) {
        board[row][col] = String.valueOf(value).charAt(0);
    }

    public int getValues(int row, int col) {
        return values[row][col];
    }

    public void setValues(int row, int col, int value) {
        values[row][col] = value;
    }

    public int getSum() {
        return sum;
    }

    public void setSum(int sum) {
        this.sum = sum;
    }

    public int getSpacesRemaining() {
        return spacesRemaining;
    }

    public void setSpacesRemaining(int spacesRemaining) {
        this.spacesRemaining = spacesRemaining;
    }
    public int getHighValue() {
        return highValue;
    }
    public void setHighValue(int highValue) {
        this.highValue = highValue;
    }
    public int getRowCount() {
        return rowCount;
    }

    public void setRowCount(int rowCount) {
        this.rowCount = rowCount;
    }

    public int getColCount() {
        return colCount;
    }

    public void setColCount(int colCount) {
        this.colCount = colCount;
    }
    public int getUserScore() {
        return userScore;
    }

    public int getCpu1Score() {
        return cpu1Score;
    }

    public int getCpu2Score() {
        return cpu2Score;
    }

}