package chapter04;

import java.util.Scanner;

public class Example04 {

	public static void main(String[] args) {
		// 학생수을 입력받아, 점수를 입력하고 점수리스트를 출력하고 총점과 평균을 분석하는 프로젝트
		boolean run = true;
		int studentNum = 0;
		int[] score = null;
		
		Scanner scan = new Scanner(System.in);
		
		while(run) {
			System.out.println("-----------------------------------------------");
			System.out.println("1.학생수 | 2.점수입력 | 3.점수리스트 | 4.분석 | 5.종료");
			System.out.println("-----------------------------------------------");
			System.out.print("선택> ");
			int selectNo = Integer.parseInt(scan.nextLine());
			
			if(selectNo == 1) {
				System.out.print("학생 수 입력> ");
				studentNum = Integer.parseInt(scan.nextLine());
				score = new int[studentNum];
			}else if(selectNo == 2) {
				for(int i=0;i<score.length;i++) {
					System.out.print("학생"+(i+1)+"의 점수 입력> ");
					score[i] = Integer.parseInt(scan.nextLine());
				}
			}else if(selectNo == 3) {
				System.out.println("점수 리스트 출력");
				for(int i=0;i<score.length;i++) {
					System.out.println("학생"+(i+1)+"의 점수: "+score[i]);
				}
				
			}else if(selectNo == 4) {
				int max = score[0];
				int sum = 0;
				double avg = 0.0;
				for(int i=0;i<score.length;i++) {
					sum+=score[i];
					if(max<score[i]) {
						max=score[i];
					}
				}
				avg = sum/(double)studentNum;
				System.out.println("최고점: "+max);
				System.out.println("총점: "+sum);
				System.out.println("평균: "+avg);
			}else if(selectNo == 5) {
				run=false;
			}else {
				System.out.println("없는 서비스 번호를 선택하셨습니다.");
			}//if
		}//while
		System.out.println("프로그램 종료");
		

	}

}
