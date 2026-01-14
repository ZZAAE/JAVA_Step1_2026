package chapter03.whileTest;

import java.util.Scanner;

public class Example05 {
	public static void main(String[] args) {
		
		int cnt, num;
		boolean run = true;
		String str ="";
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------------------------------------");
			System.out.println("1. 빵 개수만 선택 | 2.빵 개수와 종류 선택 | 3.종료");
			System.out.println("------------------------------------------");
			System.out.print("선택>>");
			
			num=scan.nextInt(); //1. 2. 3
			
			if(num<=0 || num>3) {
				System.out.println("잘못된 숫자 입력");
			}
			
			switch(num) {
			case 1 :
				System.out.println("빵 개수 입력 : ");
				cnt = scan.nextInt();
				for(int i=1;i<=cnt;i++) {
					System.out.println("빵 "+i+"개");
				}
				if(cnt<=0) {
					System.out.println("완성할 빵의 개수 오류");
				}else {
					System.out.println("빵 "+cnt+"개가 완성 되었습니다.");
				}
				break;
			case 2 :
				System.out.println("빵 개수 입력 : ");
				cnt = scan.nextInt();
				System.out.println("종류 선택 : ");
				str = scan.next();
				for(int i=1;i<=cnt;i++) {
					System.out.println(str+"빵 "+i+"개");
				}
				if(cnt<=0) {
					System.out.println("요청하신 "+str+"빵의 개수 오류.");
				}else {
					System.out.println("요청하신 "+cnt+"개의 "+str+"빵이 완성 되었습니다.");
				}
				System.out.println("요청하신 "+cnt+"개의 "+str+"빵이 완성 되었습니다.");
				break;
			case 3 :
				System.out.println("프로그램을 종료합니다.");
				run=false;
				break;
			}
		}
	}
}
