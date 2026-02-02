package game;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] mnk = readMNK(sc);

        int randomPlayersCount = readSingleInt("Enter number of RandomPlayers: ", sc);
        int sequentialPlayersCount = readSingleInt("Enter number of SequentialPlayers: ", sc);
        int humanPlayersCount = readSingleInt("Enter number of HumanPlayers: ", sc);

        List<Player> playerList = new ArrayList<>();
        for (int i = 0; i < randomPlayersCount; i++) {
            playerList.add(new RandomPlayer("RandomPlayer-" + i));
        }
        for (int i = 0; i < sequentialPlayersCount; i++) {
            playerList.add(new SequentialPlayer("SequentialPlayer-" + i));
        }
        for (int i = 0; i < humanPlayersCount; i++) {
            playerList.add(new HumanPlayer("HumanPlayer-" + i));
        }

        Competition competition = new Competition(playerList, mnk, false);

        competition.startCompetition();
        competition.printScoreTable();
        sc.close();
    }

    private static int[] readMNK(Scanner sc) {
        int[] result = new int[3];
        while (true) {
            System.out.print("Enter m, n, k: ");
            if (!sc.hasNextLine()) continue;
            Scanner lineScanner = new Scanner(sc.nextLine());
            boolean ok = true;
            for (int i = 0; i < 3; i++) {
                if (!lineScanner.hasNextInt()) {
                    ok = false;
                    break;
                }
                int val = lineScanner.nextInt();
                if (val <= 0) {
                    ok = false;
                    break;
                }
                result[i] = val;
            }
            if (ok && !lineScanner.hasNext()) return result;
            System.out.println("Invalid input. Enter exactly 3 positive integers.");
        }
    }

    private static int readSingleInt(String prompt, Scanner sc) {
        while (true) {
            System.out.print(prompt);
            if (!sc.hasNextLine()) continue;
            Scanner lineScanner = new Scanner(sc.nextLine());
            if (!lineScanner.hasNextInt()) {
                System.out.println("Invalid number, try again.");
                continue;
            }
            int val = lineScanner.nextInt();
            if (val < 0) {
                System.out.println("Number must be non-negative.");
                continue;
            }
            if (lineScanner.hasNext()) {
                System.out.println("Enter only one number.");
                continue;
            }
            return val;
        }
    }
}

