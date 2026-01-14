package chapter03.forTest;

public class For10 {
	public static void main(String[] args) {
		String[] a = {"전사", "마법사", "궁수"};
		int[] b = {1000, 1500, 1200};
		int sum=0;
		
		for(int i=1;i<=3;i++) {
			sum=0;
			System.out.println("=== "+a[i-1]+" ===");
			for(int j=1;j<=4;j++) {
				sum+=(b[i-1]*j);
				System.out.println("레벨 "+j+" -> "+(j+1)+": "+(b[i-1]*j)+"골드, 누적: "+sum+"골드");
			}
			System.out.println(a[i-1]+" 총 획득 골드: "+sum+"골드");
			System.out.println();
		}
		System.out.println("게임 끝! 모험을 즐기세요!");
	}
}
