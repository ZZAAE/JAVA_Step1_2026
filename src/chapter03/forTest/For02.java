package chapter03.forTest;

public class For02 {

	public static void main(String[] args) {

		System.out.println("1부터 100까지 합 출력");

		int i;
		int sum = 0;

		for (i = 1; i <= 100; i++) {
			System.out.print(i+" ");
			sum += i;
		}
		System.out.println();
		System.out.println(sum);

	}

}
