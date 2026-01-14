package chapter03.forTest;

public class For09 {
	public static void main(String[] args) {
		
		String[] ix = {"연필", "공책", "지우개"};
		int[] ixx = {500, 1000, 300};
		
		for(int i=1;i<=3;i++) {
			System.out.println("===" + ix[i-1] + "===");
			for(int j=1;j<=5;j++) {
				System.out.println(ix[i-1]+ " " + j + "개: " + j*ixx[i-1]+"원");
			}
			System.out.println();
		}
		
		/*
		System.out.println("=== 연필 ===");
		for(int i=1;i<=5;i++) {
				System.out.println("연필 "+i + "개: " + i*500+"원");
		}
		System.out.println();
		
		System.out.println("=== 공책 ===");
		for(int i=1;i<=5;i++) {
				System.out.println("공책 "+i + "개: " + i*1000+"원");
		}
		System.out.println();
		
		System.out.println("=== 지우개 ===");
		for(int i=1;i<=5;i++) {
				System.out.println("지우개 "+i + "개: " + i*300+"원");
		}*/
	}
}
