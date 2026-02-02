package md2html;

import java.io.*;
import java.util.*;

public class Md2Html {
    private static final Map<String, String> TAGS_MD2HTML = new HashMap<>();

    static {
        TAGS_MD2HTML.put("*", "em");
        TAGS_MD2HTML.put("**", "strong");
        TAGS_MD2HTML.put("--", "s");
        TAGS_MD2HTML.put("_", "em");
        TAGS_MD2HTML.put("__", "strong");
        TAGS_MD2HTML.put("`", "code");
        TAGS_MD2HTML.put("%", "var");
    }

    private static String parseInline(String text) {
        StringBuilder sb = new StringBuilder();
        MyStack stack = new MyStack();

        int i = 0;
        while (i < text.length()) {
            char c = text.charAt(i);

            switch (c) {
                case '<' -> {sb.append("&lt;"); i++; continue;}
                case '>' -> {sb.append("&gt;"); i++; continue;}
                case '&' -> {sb.append("&amp;"); i++; continue;}
            }

            if (c == '\\' && i + 1 < text.length()) {
                sb.append(text.charAt(i + 1));
                i += 2;
                continue;
            }

            String twoSymbolTag = (i + 1 < text.length()) ? text.substring(i, i + 2) : "";
            if (TAGS_MD2HTML.containsKey(twoSymbolTag)) {
                if (!stack.isEmpty() && twoSymbolTag.equals(stack.peek())) {
                    sb.append("</").append(TAGS_MD2HTML.get(twoSymbolTag)).append(">");
                    stack.pop();
                } else if (findClosing(text, i + 2, twoSymbolTag)) {
                    sb.append("<").append(TAGS_MD2HTML.get(twoSymbolTag)).append(">");
                    stack.push(twoSymbolTag);
                } else {
                    sb.append(twoSymbolTag);
                }
                i += 2;
                continue;
            }

            String oneSymbolTag = String.valueOf(c);
            if (TAGS_MD2HTML.containsKey(oneSymbolTag)) {
                if (!stack.isEmpty() && oneSymbolTag.equals(stack.peek())) {
                    sb.append("</").append(TAGS_MD2HTML.get(oneSymbolTag)).append(">");
                    stack.pop();
                } else if (findClosing(text, i + 1, oneSymbolTag)) {
                    sb.append("<").append(TAGS_MD2HTML.get(oneSymbolTag)).append(">");
                    stack.push(oneSymbolTag);
                } else {
                    sb.append(oneSymbolTag);
                }
                i++;
                continue;
            }
            sb.append(c);
            i++;
        }

        while (!stack.isEmpty()) {
            String tag = stack.pop();
            sb.append("</").append(TAGS_MD2HTML.get(tag)).append(">");
        }

        return sb.toString();
    }

    protected static boolean findClosing(String text, int start, String marker) {
        for (int i = start; i < text.length() - marker.length() + 1; i++) {
            if (text.startsWith("\\", i)) {
                i++;
                continue;
            }
            if (text.startsWith(marker, i)) {
                return true;
            }
        }
        return false;
    }

    protected static String parseBlock(String line) {
        int i = 0;
        while (i < line.length() && line.charAt(i) == '#') {
            i++;
        }

        if (i > 0 && i <= 6 && i < line.length() && line.charAt(i) == ' ') {
            String header = line.substring(i + 1);
            return "<h" + i + ">" + parseInline(header) + "</h" + i + ">";
        } else {
            return "<p>" + parseInline(line) + "</p>";
        }
    }

    public static void main(String[] args) {
        if (args.length < 2) {
            throw new IllegalArgumentException("2 arguments required");
        }

        String inputFilename = args[0];
        String outputFilename = args[1];

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(inputFilename), "UTF-8"));
             BufferedWriter writer = new BufferedWriter(
                     new OutputStreamWriter(new FileOutputStream(outputFilename), "UTF-8"))
        ) {
            StringBuilder paragraph = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    if (!paragraph.isEmpty()) {
                        writer.write(parseBlock(paragraph.toString()));
                        writer.newLine();
                        paragraph.setLength(0);
                    }
                } else {
                    if (!paragraph.isEmpty()) {
                        paragraph.append('\n');
                    }
                    paragraph.append(line);
                }
            }

            if (!paragraph.isEmpty()) {
                writer.write(parseBlock(paragraph.toString()));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
