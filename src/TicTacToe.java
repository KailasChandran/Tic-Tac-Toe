public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        int row = 0;
        int col = 0;
        char symbol = 'X';

        placeMove(row, col, symbol);

        System.out.println(board[row][col]);
    }

    static void placeMove(int row, int col, char symbol) {
        board[row][col] = symbol;
    }
}
