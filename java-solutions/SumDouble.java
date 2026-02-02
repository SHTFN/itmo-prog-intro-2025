public class SumDouble {
	public static void main(String[] args) {
		double sum = 0;

		for (String arg : args) {
			int left = -1;
			for (int right = 0; right < arg.length(); right++) {
				char c = arg.charAt(right);
				if (!Character.isWhitespace(c)) {
					if (left == -1) {
						left = right;
					}
				} else {
					if (left != -1) {
						String number = arg.substring(left, right);
						sum += Double.parseDouble(number);
						left = -1;
					}
				}
			}
			if (left != -1) {
				String number = arg.substring(left);
				sum += Double.parseDouble(number);
			}
		}
		System.out.println(sum);
	}
}
