public class ChessBoard {
    public static final int MAX_ROW = 8;
    public static final int MIN_ROW = 1;

    public static boolean withinChessboard(char col, int row) {
        return isValidCol(col) && row >= MIN_ROW && row <= MAX_ROW;
    }
    public static boolean isValidCol(char col) {
        col = Character.toLowerCase(col);
        return col >= 'a' && col <= 'h';
    }
    public static int colToInt(char col) {
        return (Character.toLowerCase(col) - 'a') + 1;
    }
}
