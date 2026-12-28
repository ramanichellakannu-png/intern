package day7;


public class sudoku{

    // STEP 1: Solve Sudoku
    static boolean solveSudoku(int[][] board) {

        // Find an empty cell
        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    // Try numbers from 1 to 9
                    for (int num = 1; num <= 9; num++) {

                        // Check whether number is valid
                        if (isValid(board, row, col, num)) {

                            // Place the number
                            board[row][col] = num;

                            // Solve the remaining Sudoku
                            if (solveSudoku(board)) {
                                return true;
                            }

                            // Undo the wrong choice
                            board[row][col] = 0;
                        }
                    }

                    // No number worked
                    return false;
                }
            }
        }

        // No empty cells means Sudoku is solved
        return true;
    }


    // STEP 2: Check whether a number is valid
    static boolean isValid(
        int[][] board, int row, int col, int num
    ) {

        // Check the row
        for (int j = 0; j < 9; j++) {

            if (board[row][j] == num) {
                return false;
            }
        }

        // Check the column
        for (int i = 0; i < 9; i++) {

            if (board[i][col] == num) {
                return false;
            }
        }

        // Find starting position of 3x3 box
        int startRow = (row / 3) * 3;
        int startCol = (col / 3) * 3;

        // Check the 3x3 box
        for (int i = startRow; i < startRow + 3; i++) {

            for (int j = startCol; j < startCol + 3; j++) {

                if (board[i][j] == num) {
                    return false;
                }
            }
        }

        return true;
    }


    // STEP 3: Print Sudoku
    static void printBoard(int[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                System.out.print(board[row][col] + " ");

                if (col == 2 || col == 5) {
                    System.out.print("| ");
                }
            }

            System.out.println();

            if (row == 2 || row == 5) {
                System.out.println("---------------------");
            }
        }
    }


    // STEP 4: Main method
    public static void main(String[] args) {

        int[][] board = {

            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},

            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},

            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        System.out.println("Original Sudoku:");
        printBoard(board);

        if (solveSudoku(board)) {

            System.out.println("\nSolved Sudoku:");
            printBoard(board);

        } else {

            System.out.println("No solution exists.");
        }
    }
}
