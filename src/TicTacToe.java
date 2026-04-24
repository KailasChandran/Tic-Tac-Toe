public class TicTacToe {

    static char[][] board = {
        {'-', '-', '-'},
        {'-', '-', '-'},
        {'-', '-', '-'}
    };

    public static void main(String[] args) {
        int row = 1;
        int col = 1;
        System.out.println(isValidMove(row, col));
    }

    static boolean isValidMove(int row, int col) {
        boolean isRowValid = row >= 0 && row < 3;
        boolean isColValid = col >= 0 && col < 3;

        if (!isRowValid || !isColValid) {
            return false;
        }

        boolean isCellEmpty = board[row][col] == '-';
        return isCellEmpty;
    }
}
