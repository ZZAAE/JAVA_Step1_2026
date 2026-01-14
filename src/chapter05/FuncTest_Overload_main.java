package chapter05;

public class FuncTest_Overload_main {

	public static void main(String[] args) {

		FuncTest08 obj = new FuncTest08();
		
		obj.getResult(5);
		obj.getResult('A');
		obj.getResult("월요일 입니다.");
		obj.getResult(3, "월요일 입니다.");

	}

}
