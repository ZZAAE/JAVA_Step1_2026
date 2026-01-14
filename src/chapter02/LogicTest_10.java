package chapter02;

public class LogicTest_10 {

	public static void main(String[] args) {

		int num1 = 10;
		int i = 2;

		boolean value = ((i += 2) < 10 && (num1 += 2) < 10); // F
		System.out.println(i);
		System.out.println(num1);
		System.out.println(value);
		System.out.println("------------------");

		value = ((i += 2) < 10 || (num1 += 2) < 10); // T
		System.out.println(i);
		System.out.println(num1);
		System.out.println(value);

	}

}
