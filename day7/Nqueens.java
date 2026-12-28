package day7;


public class Nqueens {

    // Step 1: Check whether placing a queen is safe
    static boolean isSafe(char[][] board, int row, int col, int n) {

        // Check the same column in previous rows
        for (int i = 0; i < row; i++) {
            if (board[i][col] == 'Q') {
                return false;
            }
        }

        // Check upper-left diagonal
        for (int i = row - 1, j = col - 1;
             i >= 0 && j >= 0;
             i--, j--) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        // Check upper-right diagonal
        for (int i = row - 1, j = col + 1;
             i >= 0 && j < n;
             i--, j++) {

            if (board[i][j] == 'Q') {
                return false;
            }
        }

        return true;
    }


    // Step 2: Solve N Queens using recursion
    static boolean solveNQueens(char[][] board, int row, int n) {

        // Base case: All queens are placed
        if (row == n) {
            return true;
        }

        // Try every column in the current row
        for (int col = 0; col < n; col++) {

            if (isSafe(board, row, col, n)) {

                // Place queen
                board[row][col] = 'Q';

                // Move to the next row
                if (solveNQueens(board, row + 1, n)) {
                    return true;
                }

                // Backtracking: Remove queen
                board[row][col] = '.';
            }
        }

        return false;
    }


    // Step 3: Print the board
    static void printBoard(char[][] board, int n) {

        for (int i = 0; i < n; i++) {

            for (int j = 0; j < n; j++) {
                System.out.print(board[i][j] + " ");
            }

            System.out.println();
        }
    }


    // Step 4: Main method
    public static void main(String[] args) {

        int n = 4;

        char[][] board = new char[n][n];

        // Fill the board with empty cells
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                board[i][j] = '.';
            }
        }

        if (solveNQueens(board, 0, n)) {

            System.out.println("N Queens Solution:");
            printBoard(board, n);

        } else {

            System.out.println("No solution exists.");
        }
    }
}

