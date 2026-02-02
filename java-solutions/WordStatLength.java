import java.io.*;
import java.util.*;

public class WordStatLength {
    public static boolean isWordChar(char ch) {
        return Character.isLetter(ch) || ch == '\'' || Character.getType(ch) == Character.DASH_PUNCTUATION;
    }

    public static void main(String[] args) {
        String inputFilename = args[0];
        String outputFilename = args[1];

        Map<String, Integer> wordCounts = new LinkedHashMap<>();

        try (MyScanner sc = new MyScanner(new FileReader(inputFilename))) {
            while (sc.hasNext()) {
                String token = sc.next();
                StringBuilder wordBuilder = new StringBuilder();

                for (int i = 0; i <= token.length(); i++) {
                    char c;
                    if (i < token.length()) {
                        c = token.charAt(i);
                    } else {
                        c = ' ';
                    }

                    if (isWordChar(c)) {
                        wordBuilder.append(c);
                    } else {
                        if (wordBuilder.length() > 0) {
                            String word = wordBuilder.toString().toLowerCase();
                            wordCounts.put(word, wordCounts.getOrDefault(word, 0) + 1);
                            wordBuilder.setLength(0);
                        }
                    }
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        } catch (IOException e) {
            System.out.println("Failed to open file: " + e.getMessage());
        }

        List<Map.Entry<String, Integer>> entries = new ArrayList<>(wordCounts.entrySet());
        entries.sort(new Comparator<Map.Entry<String, Integer>>() {
            public int compare(Map.Entry<String, Integer> e1, Map.Entry<String, Integer> e2) {
                return e1.getKey().length() - e2.getKey().length();
            }
        });

        try (BufferedWriter writer = new BufferedWriter(
                new OutputStreamWriter(
                        new FileOutputStream(outputFilename),
                        "UTF-8"
                )
        )) {
            for (Map.Entry<String, Integer> entry : entries) {
                writer.write(entry.getKey() + " " + entry.getValue());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Failed to open file: " + e.getMessage());
        }
    }
}
