package chapter05;

public class Example02 {
	
	public static int sum(int num1, int num2) {
		return num1+num2;
	}
	public static void total(int num1, int num2) {
		System.out.println("void 메소드 출력: "+(num1+num2));
	}

	public static void main(String[] args) {

		int num1=10;
		int num2=20;
		
		//반환값이 있는 메서드
		int result=sum(num1, num2);
		System.out.println("반환값 출력: "+result);
		
		//반환값이 없는 메서드
		total(num1, num2);

	}

}
