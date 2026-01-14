package chapter03.whileTest;

import java.util.Scanner;

public class Example03 {
	public static void main(String[] args) {
		
		int balance = 0; //예금, 출금
		boolean run = true; //switch역할
		int money, num;
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("-------------------------------------");
			System.out.println("1.예금 | 2.출금 | 3.잔고 | 4.종료");
			System.out.println("-------------------------------------");
			System.out.print("선택> ");
			num = Integer.parseInt(scan.nextLine());
			
			switch(num) {
			case 1 : 
				System.out.print("입금할 금액을 입력하세요 : ");
				money = Integer.parseInt(scan.nextLine());
				balance+=money;
				System.out.println("입금액 > "+ money);
				break;
			
			case 2 : 
				System.out.print("출금할 금액을 입력하세요 : ");
				money = Integer.parseInt(scan.nextLine());
				balance-=money;
				System.out.println("출금액 > "+ money);
				break;
			case 3 : 
				System.out.println("잔고 > "+balance);
				break;
			case 4 :
				run = false;
				System.out.println("종료");
				break;
			}
			
			
		}
	}
}
