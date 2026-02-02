import java.io.*;
import java.util.*;

public class Wspp {
    public static boolean isValidSymbol(char c) {
        return Character.isLetter(c) || c == '\'' ||
                Character.getType(c) == Character.DASH_PUNCTUATION;
    }

    public static void main(String[] args) {
        String inputFilename = args[0];
        String outputFilename = args[1];

        Map<String, IntList> wordPositions = new LinkedHashMap<>();

        int index = 1;

        try (MyScanner sc = new MyScanner(inputFilename, "UTF-8")) {
            while (sc.hasNext()) {
                String token = sc.next();
                int pos = 0;
                while (pos < token.length()) {
                    char c = token.charAt(pos);
                    if (!isValidSymbol(c)) {
                        pos++;
                        continue;
                    }

                    int start = pos;
                    while (pos < token.length() && isValidSymbol(token.charAt(pos))) {
                        pos++;
                    }

                    String word = token.substring(start, pos).toLowerCase();
                    wordPositions.putIfAbsent(word, new IntList());
                    wordPositions.get(word).add(index);
                    index++;
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Failed to open file: " + e.getMessage());
        }

        List<Map.Entry<String, IntList>> entries = new ArrayList<>(wordPositions.entrySet());
        entries.sort(new Comparator<Map.Entry<String, IntList>>() {
            public int compare(Map.Entry<String, IntList> e1, Map.Entry<String, IntList> e2) {
                return Integer.compare(e1.getValue().size(), e2.getValue().size());
            }
        });

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(outputFilename),
                        "UTF-8"
                )
        )) {
            for (Map.Entry<String, IntList> entry : wordPositions.entrySet()) {
                String word = entry.getKey();
                IntList positions = entry.getValue();
                int count = positions.size();

                writer.write(word + " " + count);
                for (int i = 0; i < positions.size(); i++) {
                    writer.write(" " + positions.get(i));
                }
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("Failed to write file: " + e.getMessage());
        }
    }
}
