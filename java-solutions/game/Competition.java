package game;

import java.util.*;

public class Competition {
    private Map<Player, Integer> scoreTable = new HashMap<>();
    private final List<Player> players;
    int m;
    int n;
    int k;
    boolean log = false;

    public Competition(List<Player> players, int[] mnk, boolean log) {
        this.players = players;
        this.m = mnk[0];
        this.n = mnk[1];
        this.k = mnk[2];
        this.log = log;

        for (Player player : players) {
            scoreTable.put(player, 0);
        }
    }

    public void startCompetition() {
        for (int i = 0; i < players.size(); i++) {
            for (int j = i + 1; j < players.size(); j++) {
                Player a = players.get(i);
                Player b = players.get(j);

                playGame(a, b);
                playGame(b, a);
            }
        }
    }

    private void playGame(Player a, Player b) {
        Game game = new Game(log, a, b);
        int result = game.play(new TicTacToeBoard(m, n, k));
        if (log) {
            System.out.println("LOG: " + result);
        }

        switch (result) {
            case 2 -> scoreTable.merge(b, 3, Integer::sum);
            case 1 -> scoreTable.merge(a, 3, Integer::sum);
            case 0 -> {
                scoreTable.merge(a, 1, Integer::sum);
                scoreTable.merge(b, 1, Integer::sum);
            }
        }
    }

    public void printScoreTable() {
        for (Map.Entry<Player, Integer> entry : scoreTable.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
