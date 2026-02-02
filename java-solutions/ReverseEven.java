import java.util.Arrays;
import java.io.*;

public class ReverseEven {
	public static boolean isDelimeter(char c) {
		return !(Character.isDigit(c) || c == '-');
	}

	public static void main(String[] args) {
		final int ARRAY_LENGTH = 2;

		int[][] lines = new int[ARRAY_LENGTH][];
		int count = 0;
		try (MyScanner sc = new MyScanner(System.in)) {
			while (sc.hasNextLine()) {
				String line = sc.nextLine();
				int[] numbers = new int[1];
				int numCount = 0;
				int start = -1;

				for (int i = 0; i < line.length(); i++) {
					char c = line.charAt(i);
					if (!isDelimeter(c)) {
						if (start == -1) start = i;
					} else if (start != -1) {
						if (numCount == numbers.length) {
							numbers = Arrays.copyOf(numbers, numbers.length * ARRAY_LENGTH);
						}
						numbers[numCount++] = Integer.parseInt(line.substring(start, i));
						start = -1;
					}
				}

				if (start != -1) {
					if (numCount == numbers.length) {
						numbers = Arrays.copyOf(numbers, numbers.length * ARRAY_LENGTH);
					}
					numbers[numCount++] = Integer.parseInt(line.substring(start));
				}

				int[] finalNumbers = Arrays.copyOf(numbers, numCount);

				if (count == lines.length) {
					lines = Arrays.copyOf(lines, lines.length * ARRAY_LENGTH);
				}

				lines[count++] = finalNumbers;
			}
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}

		for (int i = count - 1; i >= 0; i--) {
			for (int j = lines[i].length - 1; j >= 0; j--) {
				if ((i + j) % 2 == 0) {
					System.out.print(lines[i][j] + " ");
				}
			}
			System.out.println();
		}
	}
}
