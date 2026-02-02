import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.*;

public class WsppPos {
    public static boolean isValidSymbol(char c) {
        return Character.isLetterOrDigit(c) || c == '$' || c == '_' || c == '\'' ||
                Character.getType(c) == Character.DASH_PUNCTUATION;
    }

    public static void main(String[] args) {
        // :NOTE: а если аргументов нет
        String inputFilename = args[0];
        String outputFilename = args[1];

        Map<String, PosList> wordPositions = new LinkedHashMap<>();
        int lineIndex = 1;
        int wordIndex = 1;

        try (MyScanner sc = new MyScanner(inputFilename, "UTF-8")) {
            while (sc.hasNext()) {
                String token = sc.next();
                int pos = 0;

                // :NOTE: не надо парсить токены (и переводы строк) руками, используйте сканер
                while (pos < token.length()) {
                    char c = token.charAt(pos);

                    if (c == '\n') {
                        lineIndex++;
                        pos++;
                        continue;
                    }

                    if (!isValidSymbol(c)) {
                        pos++;
                        continue;
                    }

                    int start = pos;
                    while (pos < token.length() && isValidSymbol(token.charAt(pos))) {
                        pos++;
                    }

                    String word = token.substring(start, pos).toLowerCase();
                    wordPositions.putIfAbsent(word, new PosList());
                    wordPositions.get(word).add(lineIndex, wordIndex);
                    wordIndex++;
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Failed to open file: " + e.getMessage());
        }

        int totalWords = wordIndex - 1;

        try (BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(
                new FileOutputStream(outputFilename), StandardCharsets.UTF_8))) {

            for (Map.Entry<String, PosList> entry : wordPositions.entrySet()) {
                String word = entry.getKey();
                PosList positions = entry.getValue();
                int count = positions.size();

                writer.write(word + " " + count);

                for (int i = 0; i < count; i++) {
                    int line = positions.line.get(i);
                    int index = positions.index.get(i);
                    int fromEnd = totalWords - index + 1;
                    writer.write(" " + line + ":" + fromEnd);
                }

                writer.newLine();
            }

        } catch (IOException e) {
            System.err.println("Failed to write file: " + e.getMessage());
        }
    }
}
