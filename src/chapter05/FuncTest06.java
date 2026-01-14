package chapter05;

import java.util.Scanner;

public class FuncTest06 {
	
	private static String EduStep(int edu) {
		String step = "";
		
		switch(edu) {
		case 1 :
			step="초급";
			break;
		case 2 :
			step="중급";
			break;
		case 3 : 
			step="고급";
			break;
		default :
			System.out.println("잘못 입력하셨습니다.");
		}
		
		return step;
	}

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		System.out.println("단계를 입력해주세요 (1~3)> ");
		int step1 = scan.nextInt();
		String step = EduStep(step1);
		System.out.println("현재 수업 단계는 "+step+"단계 입니다.");

	}

}
