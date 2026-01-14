package chapter06;

import java.util.Scanner;

public class CanMain09 {

	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int money = 0;
		boolean run = true;
		
		//음료 준비
		Vending ven = new Vending();
		ven.init();
		System.out.println("현재 가지고 계신 돈을 입력하여 주세요> ");
		money = Integer.parseInt(scan.nextLine());
		
		
		while(run) {
			System.out.println("======================");
			ven.showCans(money);
			System.out.println("======================");
			System.out.println("음료를 입력하여 주세요(취소는 0)> ");
			String name = scan.nextLine();
			if(name.equals("0")) {
				run = false;
			}
			ven.outCan(name);
			money=ven.getMoney();
		}
		
		System.out.println("프로그램 종료");
		
		

	}

}
