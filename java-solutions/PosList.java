public class PosList {
    IntList line = new IntList();
    IntList index = new IntList();

    public void add(int l, int i) {
        line.add(l);
        index.add(i);
    }

    public int size() {
        return line.size();
    }
}