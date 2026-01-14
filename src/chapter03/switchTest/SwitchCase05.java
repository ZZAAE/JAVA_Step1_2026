package chapter03.switchTest;

public class SwitchCase05 {

	public static void main(String[] args) {

		int num = (int)(Math.random()*10)+1; // 1~10 중 랜덤하게 하나 추출

		switch (num) {
		case 1: case 2: case 3:
			System.out.println("0점~");
			break;
			
		default:
			System.out.println(num + "점~");
			
		}

		
	}

}
