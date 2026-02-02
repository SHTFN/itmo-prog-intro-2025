import java.util.*;

public class IntList {
    private int LIST_LENGTH = 2;
    private int[] data = new int[LIST_LENGTH];
    private int length = 0;

    public int get(int index) {
        return data[index];
    }

    public void add(int value) {
        if (data.length == length) {
            data = Arrays.copyOf(data, data.length * LIST_LENGTH);
        }
        data[length++] = value;
    }

    public int size() {
        return length;
    }
}