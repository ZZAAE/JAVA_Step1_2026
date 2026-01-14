package chapter02;

import java.util.Scanner;

public class Example07 {

	public static void main(String[] args) {

		// 두 개의 숫자를 입력 받아서 첫 번째(num1) 숫자가 두 번째(num2) 숫자보다
		// 큰지 여부를 출력하는 프로그램을 작성하세요.

		Scanner scan = new Scanner(System.in);
		System.out.print("첫번째 숫자 입력: ");
		int num1 = scan.nextInt();
		System.out.print("두번째 숫자 입력: ");
		int num2 = scan.nextInt();

		String result = num1 > num2 ? "첫번째 숫자가 더 큽니다." : "두번째 숫자가 더 크거나 같습니다.";
		System.out.println(result);
		

	}

}
