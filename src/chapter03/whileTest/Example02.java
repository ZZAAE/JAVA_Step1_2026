package chapter03.whileTest;

public class Example02 {

	public static void main(String[] args) {

		// 팩토리얼 알고리즘
				/*
				 * 5! -> 5x4x3x2x1 => n! -> n*(n-1)*(n-2)*(n-3)*(n-4)
				 */
		int number=5;
		int factorial=1;
		//
		while(number>0) {
			factorial*=number;
			number--;
		}
		System.out.println("팩토리얼 결과 값 : " +factorial);
	}

}
