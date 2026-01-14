package chapter02;

import java.util.Scanner;

public class Example13 {

	public static void main(String[] args) {
		/*
		 * 1. Scanner를 이용하여 나이와 인원수를 입력받으세요.
		 * 2. 기본 입장료는 1인당 20,000원입니다.
		 * 3. 나이에 따른 할인율을 적용하세요.
		 *    - 7세 미만: 무료 (0원)
		 *    - 13세 미만: 50% 할인
		 *    - 65세 이상: 30% 할인
		 *    - 그 외: 정상가
		 * 4. 총 입장료를 계산하세요.
		 * 5. 5명 이상이면 단체 할인 10%를 추가로 적용하세요.
		 * 6. 삼항연산자를 활용하여 할인 적용 여부를 출력하세요.
		 */
		
		Scanner scan = new Scanner(System.in);
		System.out.print("나이: ");
		int age = scan.nextInt();
		System.out.print("인원수: ");
		int people = scan.nextInt();
		
		int basePrice = 20000;
		boolean isGroupDiscount = people>=5;
		
		int price = age<7 ? 0 : (age<13 ? basePrice/2 : (age>=65 ? (basePrice*70)/100 : basePrice));
		int totalPrice = price*people;
		String result = isGroupDiscount ? "단체할인 10% 적용: " + (totalPrice*90)/100 : "단체할인 X: " + totalPrice;
		
		//꾸미기용
		String ageDiscount = age<7 ? "무료" : (age<13 ? "50% 할인" : (age>=65 ? "30% 할인" : "정상가"));
		
		System.out.print(ageDiscount+ ", ");
		System.out.println(result);
		
		

	}

}
