package chapter03.forTest;

import java.util.Scanner;

public class For03 {

	public static void main(String[] args) {
		// 입력받은 수를 초과하면 반복문을 멈추는 조건
		int i, sum = 0;
		
		Scanner scan = new Scanner(System.in);
		System.out.println("정수를 입력하세요 : ");
		int num=scan.nextInt();
		
		for(i=1;;i++) {
			sum+=i;
			System.out.println(i+" ");
			if (sum>num) {
				break;
			}
		}
		
		System.out.println();
		System.out.println(i+"까지의 총 합: " + sum);
		
	}

}
