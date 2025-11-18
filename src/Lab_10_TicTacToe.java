import java.util.Scanner;

public class Lab_10_TicTacToe {

    private static final int ROWS = 3;
    private static final int COLS = 3;
    private static String board[][] = new String[ROWS][COLS];
    private static Scanner console = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("TicTacToe - Lab 10 - Tom Wulf - Fall 2024");
        boolean playAgain = true;

        while (playAgain) {
            playGame();
            playAgain = Main.getYNConfirm(console, "Play again?");
        }

        System.out.println("Thanks for playing. Goodbye!");
    }

    // The main single game loop
    private static void playGame() {
        clearBoard();
        String player = "X";
        int moves = 0;
        boolean gameOver = false;

        while (!gameOver) {
            display();
            System.out.println("Player " + player + "'s turn.");
            int row = Main.getRangedInt(console, "Enter row", 1, ROWS) - 1; // convert to 0-based
            int col = Main.getRangedInt(console, "Enter column", 1, COLS) - 1;

            while (!isValidMove(row, col)) {
                System.out.println("Invalid move - cell already occupied. Try again.");
                // show re-prompt screenshot point
                row = Main.getRangedInt(console, "Enter row", 1, ROWS) - 1;
                col = Main.getRangedInt(console, "Enter column", 1, COLS) - 1;
            }

            board[row][col] = player;
            moves++;

            // Check for win
            if (isWin(player)) {
                display();
                System.out.println("Player " + player + " WINS!");
                gameOver = true;
            } else if (isTie(moves)) {
                display();
                System.out.println("Game is a TIE!");
                gameOver = true;
            } else {
                // toggle player
                player = player.equals("X") ? "O" : "X";
            }
        }
    }

    // Set all board cells to a single space (empty)
    private static void clearBoard() {
        for (int r = 0; r < ROWS; r++) {
            for (int c = 0; c < COLS; c++) {
                board[r][c] = " ";
            }
        }
    }

    // Display board with 1-based row/col labels
    private static void display() {
        System.out.println();
        System.out.println("   1   2   3");
        for (int r = 0; r < ROWS; r++) {
            System.out.print((r + 1) + " ");
            for (int c = 0; c < COLS; c++) {
                System.out.print(" " + board[r][c] + (c < COLS - 1 ? " |" : ""));
            }
            System.out.println();
            if (r < ROWS - 1) {
                System.out.println("  ---+---+---");
            }
        }
        System.out.println();
    }

    // Check if a move is valid (cell is blank)
    private static boolean isValidMove(int row, int col) {
        return board[row][col].equals(" ");
    }

    // Check for any kind of win for the given player
    private static boolean isWin(String player) {
        return isRowWin(player) || isColWin(player) || isDiagonalWin(player);
    }

    private static boolean isRowWin(String player) {
        for (int r = 0; r < ROWS; r++) {
            boolean win = true;
            for (int c = 0; c < COLS; c++) {
                if (!board[r][c].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private static boolean isColWin(String player) {
        for (int c = 0; c < COLS; c++) {
            boolean win = true;
            for (int r = 0; r < ROWS; r++) {
                if (!board[r][c].equals(player)) {
                    win = false;
                    break;
                }
            }
            if (win) return true;
        }
        return false;
    }

    private static boolean isDiagonalWin(String player) {
        // main diagonal
        boolean mainDiag = true;
        for (int i = 0; i < ROWS; i++) {
            if (!board[i][i].equals(player)) {
                mainDiag = false;
                break;
            }
        }
        if (mainDiag) return true;

        // anti-diagonal
        boolean antiDiag = true;
        for (int i = 0; i < ROWS; i++) {
            if (!board[i][ROWS - 1 - i].equals(player)) {
                antiDiag = false;
                break;
            }
        }
        return antiDiag;
    }

    // Tie: all spaces filled AND no player has won
    // moves is a count of how many moves have been made (pass into function)
    private static boolean isTie(int moves) {
        if (moves < ROWS * COLS) return false;
        // Full board and no winner implies a tie
        if (!isWin("X") && !isWin("O")) return true;
        return false;
    }
}
