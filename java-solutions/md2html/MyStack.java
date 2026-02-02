package md2html;

import java.util.Arrays;

public class MyStack {
    private final int INIT_SIZE = 2;
    private String[] data = new String[INIT_SIZE];
    private int size = 0;

    public void push(String value) {
        if (size == data.length) {
            data = Arrays.copyOf(data, data.length * INIT_SIZE);
        }
        data[size++] = value;
    }

    public String pop() {
        if (size == 0) {
            return null;
        }
        String value = data[--size];
        data[size] = null;
        return value;
    }

    public String peek() {
        if (size == 0) {
            return null;
        }
        return data[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int getSize() {
        return size;
    }
}