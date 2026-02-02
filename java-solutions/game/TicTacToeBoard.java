package game;

import java.util.Arrays;
import java.util.Map;

public class TicTacToeBoard implements Board, Position {
    private static final Map<Cell, Character> SYMBOLS = Map.of(
            Cell.X, 'X',
            Cell.O, 'O',
            Cell.E, '.'
    );

    private final Cell[][] cells;
    private Cell turn;
    private final int m;
    private final int n;
    private final int k;

    public TicTacToeBoard(int m, int n, int k) {
        this.m = m;
        this.n = n;
        this.k = k;
        this.cells = new Cell[m][n];
        for (Cell[] row : cells) {
            Arrays.fill(row, Cell.E);
        }
        turn = Cell.X;
    }

    @Override
    public Position getPosition() {
        return this;
    }

    @Override
    public Cell getCell() {
        return turn;
    }

    private int countLine(int row, int col, int rowDir, int colDir, Cell value) {
        int count = 0;
        int rowIndex = row + rowDir;
        int colIndex = col + colDir;

        while (rowIndex >= 0 && rowIndex < m && colIndex >= 0 && colIndex < n && cells[rowIndex][colIndex] == value) {
            count++;
            rowIndex += rowDir;
            colIndex += colDir;
        }

        return count;
    }

    private boolean checkWin(int row, int col, Cell value) {
        int[][] dirs = {
                {0, 1},
                {1, 0},
                {1, 1},
                {1, -1}
        };

        for (int[] dir : dirs) {
            int rowDir = dir[0];
            int colDir = dir[1];

            int count = 1;
            count += countLine(row, col, rowDir, colDir, value);
            count += countLine(row, col, -rowDir, -colDir, value);

            if (count >= k) {
                return true;
            }
        }
        return false;
    }

    @Override
    public Result makeMove(final Move move) {
        if (!isValid(move)) {
            return Result.LOSE;
        }

        cells[move.getRow()][move.getColumn()] = move.getValue();

        if (checkWin(move.getRow(), move.getColumn(), move.getValue())) {
            return Result.WIN;
        }

        boolean hasEmpty = false;
        for (Cell[] row : cells) {
            for (Cell col : row) {
                if (col == Cell.E) {
                    hasEmpty = true;
                }
            }
        }
        if (!hasEmpty) {
            return Result.DRAW;
        }

        turn = turn == Cell.X ? Cell.O : Cell.X;
        return Result.UNKNOWN;
    }

    @Override
    public boolean isValid(final Move move) {
        return 0 <= move.getRow() && move.getRow() < m
                && 0 <= move.getColumn() && move.getColumn() < n
                && cells[move.getRow()][move.getColumn()] == Cell.E
                && turn == getCell();
    }

    @Override
    public Cell getCell(final int r, final int c) {
        return cells[r][c];
    }

    @Override
    public int getRowCount() {
        return m;
    }

    @Override
    public int getColCount() {
        return n;
    }

    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder(" ");
        for (int i = 0; i < n; i++) {
            sb.append(i + 1).append(" ");
        }
        for (int r = 0; r < m; r++) {
            sb.append("\n");
            sb.append(r + 1);
            for (int c = 0; c < n; c++) {
                sb.append(SYMBOLS.get(cells[r][c])).append(" ");
            }
        }
        return sb.toString();
    }
}
