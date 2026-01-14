package chapter05;

public class MethodTest12 {

	public static int add(int a, int b) {
		int sum = 0;
		sum= a + b;
		
		return sum;
	}
	
	public static double add(double a, double b) {
		double sum = 0;
		sum= a + b;
		
		return sum;
	}
	
	public static void main(String[] args) {
		int sum = add(5, 7);
		double sumDouble = add(3.5, 7.2);

		System.out.println("합계(int): " + sum);
		System.out.println("합계(double): " + sumDouble);

	}

}
