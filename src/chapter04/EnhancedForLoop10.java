package chapter04;

public class EnhancedForLoop10 {

	public static void main(String[] args) {


		int numbers[] = {10, 20, 30, 40, 50};
		
		
		//EnhancedFor
		for(int a:numbers) {
			System.out.print(a+" ");
		}
		System.out.println();
		
		int num[] = { 5, 10, 15, 20, 25 };
		int sum = 0;
		
		//EnhancedFor 누적값
		for(int a:num) {
			System.out.print(a+" ");
			sum+=a;
		}
		System.out.println("\n누적값: "+sum);

	}

}
