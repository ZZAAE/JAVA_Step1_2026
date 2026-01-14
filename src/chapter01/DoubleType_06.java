package chapter01;

public class DoubleType_06 {

	public static void main(String[] args) {
		
		// 정수와 실수 중 크기가 같다면 정밀한 타입으로 자동 형 변환
		int aVal = 10;
		float bVal = 10.5f;
//		int result1 = aVal+bVal;
		float result2 = aVal+bVal;
		
		System.out.println(
			    ((Object)(result2)).getClass().getName()
			    );
		System.out.println("aVal+bVal: "+ result2);		
	}

}
