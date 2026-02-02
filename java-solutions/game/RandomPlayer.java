package game;

import java.util.Random;

public class RandomPlayer implements Player {
    private final Random random;
    private final String name;

    public RandomPlayer(String name) {
        this.random = new Random();
        this.name = name;
    }

    public RandomPlayer(Random random, String name) {
        this.random = random;
        this.name = name;
    }

    @Override
    public Move move(final Position position, final Cell cell) {
        while (true) {
            int r = random.nextInt(position.getRowCount());
            int c = random.nextInt(position.getColCount());
            final Move move = new Move(r, c, cell);
            if (position.isValid(move)) {
                return move;
            }
        }
    }

    @Override
    public String toString() {
        return name;
    }
}
