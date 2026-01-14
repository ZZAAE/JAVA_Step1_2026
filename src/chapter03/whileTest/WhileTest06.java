package chapter03.whileTest;

import java.util.Scanner;

public class WhileTest06 {
	public static void main(String[] args) {
		
		Scanner scan = new Scanner(System.in);
		int num, cnt=0, sum=0;
		double avg;
		
		while(true) {
			System.out.print("숫자를 입력하세요(stop:0): ");
			num=scan.nextInt();
			
			if(num==0) {
				System.out.println("프로그램 종료");
				break;
			}
			cnt++;
			sum+=num;
			
		}
		
		avg=(double)(sum/cnt);
		//입력된 숫자의 개수, 총합, 평균
		System.out.println("입력된 숫자의 개수: " + cnt);
		System.out.println("총합: " +sum);
		System.out.printf("평균: %.3f", avg);
	}
}
