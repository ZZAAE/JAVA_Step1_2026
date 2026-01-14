package chapter05;

import java.util.Scanner;

public class Pastry09 {

	//멤버변수
	
	//생성자
	/*
	 public Pastry09(){
	 }
	 */
	//메서드
	public void makeBread() {
		System.out.println("빵을 만듭니다.");
	}
	//overload
	public void makeBread(int cnt) {
		for(int i=0;i<cnt;i++) {
			System.out.println((i+1)+"번째 빵을 만들었습니다.");
		}
		System.out.println("요청하신 "+cnt+"개의 빵을 모두 완료했습니다.");
	}
	//overload
	public void makeBread(int cnt, String name) {
		for(int i=0;i<cnt;i++) {
			System.out.println((i+1)+"번째 "+name+"빵을 만들었습니다.");
		}
		System.out.println("요청하신 "+cnt+"개의 "+name+"빵을 모두 완료했습니다.");
	}
		
		//----------------------------------------------
	
	void order() {
		
		boolean run = true;
		
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			int num=scan.nextInt(); //1. 2. 3
			
			if(num<=0 || num>3) {
				System.out.println("잘못된 숫자 입력");
			}
			
			switch(num) {
			case 1 :
				System.out.println("빵 개수 입력 : ");
				int cnt1 = scan.nextInt();
				makeBread(cnt1);
				break;
			case 2 :
				System.out.println("빵 개수 입력 : ");
				int cnt2 = scan.nextInt();
				System.out.println("종류 선택 : ");
				String str = scan.next();
				makeBread(cnt2, str);
				break;
			case 3 :
				System.out.println("프로그램을 종료합니다.");
				run=false;
				break;
			}
		}
	}

}
