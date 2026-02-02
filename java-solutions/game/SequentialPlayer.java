package game;

public class SequentialPlayer implements Player {
    private final String name;

    public SequentialPlayer(String name) {
        this.name = name;
    }

    @Override
    public Move move(final Position position, final Cell cell) {
        int rows = position.getRowCount();
        int cols = position.getColCount();
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                final Move move = new Move(r, c, cell);
                if (position.isValid(move)) {
                    return move;
                }
            }
        }
        throw new IllegalStateException("No valid moves");
    }

    @Override
    public String toString() {
        return name;
    }
}
