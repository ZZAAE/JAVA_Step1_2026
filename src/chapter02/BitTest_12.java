package chapter02;

public class BitTest_12 {

	public static void main(String[] args) {
		
		int num1 = 5; //0101
		int num2 = 10; //1010
		
		// Bit 연산
		int result=num1|num2;
		System.out.println(result); //1111
		
		result=num1&num2;
		System.out.println(result); //0000
		
		result=num1^num2; //XOR, 0과 1이여아만 1
		System.out.println(result);

	}

}
