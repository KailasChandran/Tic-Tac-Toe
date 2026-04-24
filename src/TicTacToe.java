import java.util.Random;
import java.util.Scanner;

public class TicTacToe {

    static char[][] board = new char[3][3];
    static char currentPlayer;
    static char playerSymbol;
    static char computerSymbol;

    public static void main(String[] args) {

        initializeBoard();
        toss();

        boolean gameOver = false;

        try (Scanner input = new Scanner(System.in)) {

            while (!gameOver) {

                printBoard();

                if (currentPlayer == playerSymbol) {

                    int slot = getUserInput(input);
                    int[] index = convertSlotToIndex(slot);
                    int row = index[0];
                    int col = index[1];

                    if (isValidMove(row, col)) {

                        placeMove(row, col, playerSymbol);

                        if (checkWin(playerSymbol)) {
                            printBoard();
                            System.out.println("Player wins!");
                            gameOver = true;
                        } else if (checkDraw()) {
                            printBoard();
                            System.out.println("Game is a draw!");
                            gameOver = true;
                        } else {
                            currentPlayer = computerSymbol;
                        }

                    } else {
                        System.out.println("Invalid move. Try again.");
                    }

                } else {

                    computerMove();

                    if (checkWin(computerSymbol)) {
                        printBoard();
                        System.out.println("Computer wins!");
                        gameOver = true;
                    } else if (checkDraw()) {
                        printBoard();
                        System.out.println("Game is a draw!");
                        gameOver = true;
                    } else {
                        currentPlayer = playerSymbol;
                    }
                }
            }
        }
    }

    static void initializeBoard() {
        for (char[] row : board) {
            for (int i = 0; i < row.length; i++) {
                row[i] = '-';
            }
        }
    }

    static void toss() {
        Random rand = new Random();
        if (rand.nextInt(2) == 0) {
            playerSymbol = 'X';
            computerSymbol = 'O';
            currentPlayer = playerSymbol;
        } else {
            playerSymbol = 'O';
            computerSymbol = 'X';
            currentPlayer = computerSymbol;
        }
    }

    static int getUserInput(Scanner input) {
        System.out.print("Enter slot (1-9): ");
        return input.nextInt();
    }

    static int[] convertSlotToIndex(int slot) {
        int row = (slot - 1) / 3;
        int col = (slot - 1) % 3;
        return new int[]{row, col};
    }

    static boolean isValidMove(int row, int col) {
        return row >= 0 && row < 3 &&
               col >= 0 && col < 3 &&
               board[row][col] == '-';
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    static void computerMove() {
        Random rand = new Random();
        int row, col;

        do {
            int slot = rand.nextInt(9) + 1;
            int[] index = convertSlotToIndex(slot);
            row = index[0];
            col = index[1];
        } while (!isValidMove(row, col));

        placeMove(row, col, computerSymbol);
        System.out.println("Computer chose slot " + (row * 3 + col + 1));
    }

    static boolean checkWin(char symbol) {

        for (int i = 0; i < 3; i++) {
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol)
                return true;

            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol)
                return true;
        }

        return (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) ||
               (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol);
    }

    static boolean checkDraw() {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == '-') return false;
            }
        }
        return true;
    }

    static void printBoard() {
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
        System.out.println();
    }
}