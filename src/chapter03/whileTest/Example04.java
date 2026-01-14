package chapter03.whileTest;

import java.util.Scanner;

public class Example04 {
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
			

			if(num==1) {
				System.out.print("입금할 금액을 입력하세요 : ");
				money = Integer.parseInt(scan.nextLine());
				if(money<=0) {
					System.out.println("0원보다 큰 금액을 입력하세요.");
				}else {
					balance+=money;
					System.out.println("입금액 > "+ money);
				}
				
			}else if(num==2) {
				System.out.print("출금할 금액을 입력하세요 : ");
				money = Integer.parseInt(scan.nextLine());
				if(money<=0) {
					System.out.println("0보다 큰 금액을 입력하세요.");
				}else if(money>balance) {
					System.out.println("잔고보다 많은 금액을 출금할 수 없습니다.");
				}else {
					balance-=money;
					System.out.println("출금액 > "+ money);
				}
				
			}else if(num==3) {
				System.out.println("잔고 > "+balance);
			}else if(num==4) {
				run = false;
				System.out.println("종료");
			}
			
		}
	}
}
