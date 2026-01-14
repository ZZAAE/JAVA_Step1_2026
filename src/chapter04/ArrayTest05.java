package chapter04;

public class ArrayTest05 {

	public static void main(String[] args) {


		char[] alpa = new char[26];
		char ch = 'A'; //65
		
		for(int i=0;i<alpa.length;i++) {
			alpa[i]=ch++;
			System.out.println(alpa[i]);
		}

	}

}
