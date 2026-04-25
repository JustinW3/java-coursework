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


    /**
     * Constructor
     * --Initializes all members to default values
     * --Row and Column are provided to create boards
     */
    Board(int rows, int cols)
    {
        board = new char[rows][cols];
        values = new int[rows][cols];
        sum = 0;
        spacesRemaining = rows * cols;
        highValue = 0;
        rowCount = rows;
        colCount = cols;

        // Call method to initialize board values are rows/cols provided
        InitBoards();
    }

    /**
     * Places random number between 1-9 on each value board space
     * Places a '*' on each space of the value array
     */
    public void InitBoards()
    {
        /**
         * Update Method based on comments
         */
        for(int row = 0; row < rowCount; row++) {
            for(int col = 0; col < colCount; col++) {
                board[row][col] = '*';
                values[row][col] = 0;
            }
        }
    }

    /**
     * Calculates the sum, max, and remaining spaces
     * of the game board
     *
     * This method should be used after each round of player moves
     */
    public void UpdateBoardData()
    {
        /**
         * Add Code Here For Method
         */
    }

    /**
     * Displays game board and board stats
     *
     * Use this method after each round of moves
     */
    public void DisplayBoard()
    {
        UpdateBoardData();
        System.out.println();
        for(int row = 0; row < rowCount; row++) {
            for(int col = 0; col < colCount; col++) {
                System.out.print(board[row][col] + "\t");
            }
            System.out.println();
        }
        System.out.println();
        DisplayBoardData();
        System.out.println();
    }

    /**
     * Displays value board
     *
     * This is a test method for the value array
     * It is not needed after you have tested your code
     */
    public void DisplayValueBoard()
    {
        for(int row = 0; row < rowCount; row++) {
            for(int col = 0; col < colCount; col++) {
                System.out.print(values[row][col] + "\t");
            }
            System.out.println();
        }
        System.out.println();
    }

    /**
     * Displays board stats
     *
     * Displays the sum, max, and spaces remaining of the game board
     */
    public void DisplayBoardData()
    {
        System.out.println("Sum Remaining: \t\t\t\t" + sum);
        System.out.println("Spaces Remaining: \t\t\t" + spacesRemaining);
        System.out.println("High Value Remaining: \t\t" + highValue);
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
}
