package chapter04;

public class ArgsTest01 {
	public static void main(String[] args) {
		//배열(Array)
		
		int numbers[] = new int[5];
		
		numbers[0]=10;
		numbers[1]=20;
		numbers[2]=30;
		numbers[3]=40;
		numbers[4]=50;
		
		int len = numbers.length;
		System.out.println("numbers의 개수: "+len);
		System.out.println();
		
		for(int i=0;i<len;i++) {
			System.out.println(i+"번 첨자의 요소: "+numbers[i]);
		}
		
	}
}
