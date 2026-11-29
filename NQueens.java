import java.util.ArrayList;

public class NQueens {
    private static boolean isSafe(int[][] board, int row, int col) {
        int n = board.length;

        for (int i = 0; i < row; i++) {
            if (board[i][col] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col - 1; i >= 0 && j >= 0; i--, j--) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        for (int i = row - 1, j = col + 1; i >= 0 && j < n; i--, j++) {
            if (board[i][j] == 1) {
                return false;
            }
        }

        return true;
    }

    private static void placeQueens(int row, int[][] board,
            ArrayList<ArrayList<Integer>> solutions) {
        int n = board.length;

        if (row == n) {
            ArrayList<Integer> solution = new ArrayList<>();
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (board[i][j] == 1) {
                        solution.add(j + 1);
                    }
                }
            }
            solutions.add(solution);
            return;
        }

        for (int col = 0; col < n; col++) {
            if (isSafe(board, row, col)) {
                board[row][col] = 1;
                placeQueens(row + 1, board, solutions);
                board[row][col] = 0;
            }
        }
    }

    public static ArrayList<ArrayList<Integer>> nQueen(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Board size cannot be negative");
        }

        int[][] board = new int[n][n];
        ArrayList<ArrayList<Integer>> solutions = new ArrayList<>();
        placeQueens(0, board, solutions);
        return solutions;
    }

    public static void main(String[] args) {
        ArrayList<ArrayList<Integer>> solutions = nQueen(4);
        for (ArrayList<Integer> solution : solutions) {
            for (int column : solution) {
                System.out.print(column + " ");
            }
            System.out.println();
        }
    }
}
