import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class MyScanner implements AutoCloseable {
    private Reader reader;
    private final int BUFFER_SIZE = 16384;
    private char[] buffer = new char[BUFFER_SIZE];
    private int bufferLimit = 0;
    private int bufferPos = 0;
    private String token;
    private int cashNum;

    public MyScanner(InputStream stream) {
        this.reader = new BufferedReader(new InputStreamReader(stream));
    }

    public MyScanner(Reader reader) {
        this.reader = reader;
    }

    public MyScanner(String input) {
        this.reader = new StringReader(input);
    }

    public MyScanner(String filename, String charset) throws IOException {
        this.reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(filename), charset)
        );
    }

    private int fillBuffer() throws IOException {
        int read = reader.read(buffer);
        bufferPos = 0;
        bufferLimit = (read == -1) ? 0 : read;
        return read;
    }

    private String nextToken() throws IOException {
        if (token != null) return token;

        StringBuilder sb = new StringBuilder();
        int read = 0;

        while (read != -1) {
            if (bufferPos >= bufferLimit) {
                read = fillBuffer();
                if (read == -1) break;
            }

            while (bufferPos < bufferLimit) {
                char c = buffer[bufferPos++];

                if (c == '\n') {
                    if (!sb.isEmpty()) {
                        bufferPos--;
                        token = sb.toString();
                        return token;
                    } else {
                        token = "\n";
                        return token;
                    }
                }

                if (Character.isWhitespace(c)) {
                    if (sb.length() > 0) {
                        token = sb.toString();
                        return token;
                    }
                } else {
                    sb.append(c);
                }
            }
        }

        if (sb.length() > 0) {
            token = sb.toString();
            return token;
        }

        return null;
    }

    public boolean hasNext() throws IOException {
        if (token != null) return true;
        token = nextToken();
        return token != null;
    }

    public String next() throws IOException {
        if (!hasNext()) throw new java.util.NoSuchElementException();
        String result = token;
        token = null;
        return result;
    }

    public boolean hasNextInt() throws IOException {
        while (hasNext()) {
            String token = this.token;
            StringBuilder num = new StringBuilder();
            int i = 0;
            while (i < token.length()) {
                int codePoint = token.codePointAt(i);
                int charCount = Character.charCount(codePoint);

                if (Character.isDigit(codePoint) || (num.length() == 0 && codePoint == '-')) {
                    num.appendCodePoint(codePoint);
                } else if (num.length() > 0) break;
                i += charCount;
            }

            if (num.length() > 0) {
                this.token = num.toString();
                try {
                    cashNum = Integer.parseInt(token);
                    return true;
                } catch (NumberFormatException e) {
                    this.token = null;
                }
            } else {
                this.token = null;
            }
        }
        return false;
    }

    public int nextInt() throws IOException {
        if (!hasNextInt()) throw new java.util.NoSuchElementException();
        int result = cashNum;
        token = null;
        return result;
    }

    public String nextLine() throws IOException {
        StringBuilder line = new StringBuilder();
        int read = 0;

        while (read != -1) {
            if (bufferPos >= bufferLimit) {
                read = fillBuffer();
                if (read == -1) break;
            }

            while (bufferPos < bufferLimit) {
                char c = buffer[bufferPos++];

                if (c == '\n') return line.toString();
                else if (c == '\r') {
                    if ((bufferPos < bufferLimit || fillBuffer() != -1) &&
                            bufferPos < bufferLimit && buffer[bufferPos] == '\n') {
                        bufferPos++;
                    }
                    return line.toString();
                } else line.append(c);
            }
        }

        if (line.length() > 0) return line.toString();
        else return null;
    }

    public boolean hasNextLine() throws IOException {
        if (bufferPos < bufferLimit) return true;
        int read = fillBuffer();
        return read != -1;
    }

    @Override
    public void close() throws IOException {
        reader.close();
    }
}
