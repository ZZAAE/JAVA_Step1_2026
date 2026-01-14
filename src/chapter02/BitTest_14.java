package chapter02;

import java.util.Scanner;

public class BitTest_14 {

	public static void main(String[] args) {
		// 키보드 입력값 받기

		Scanner scan = new Scanner(System.in);

		System.out.println("첫번째 숫자 입력: ");
		int num1 = scan.nextInt();
		System.out.println("두번째 숫자 입력: ");
		int num2 = scan.nextInt();

		int andResult = num1 & num2;		
		int orResult = num1 | num2;
		int xorResult = num1 ^ num2;
		
		System.out.println("비트 AND 결과: " + andResult);
		System.out.println("비트 OR 결과: " + orResult);
		System.out.println("비트 XOR 결과: " + xorResult);
		
	}

}
