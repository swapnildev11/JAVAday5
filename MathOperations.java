package Sep27;

public class MathOperations {

	public int multiply(int a, int b) {
		return a * b;
	}

	public double multiply(double a, double b) {

		return a * b;
	}

	public int multiply(int a, int b, int c) {
		return a * b * c;
	}

	public int multiply(int arr[]) {
		int mul = 1;
		for (int i = 0; i < arr.length; i++) {
			mul *= arr[i];
		}
		return mul;
	}

	public static void main(String[] args) {
		MathOperations o1 = new MathOperations();
		int arr[] = { 2, 3, 4 };
		System.out.println(o1.multiply(2, 3) + "\n" + o1.multiply(1.5, 2.0) + "\n" + o1.multiply(2, 3, 4) + "\n"
				+ o1.multiply(arr));

	}

}
