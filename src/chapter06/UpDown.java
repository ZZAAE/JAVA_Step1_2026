package chapter06;

public class UpDown {
	
	int ans = (int)(Math.random()*50)+1;
	int cnt=1;
	boolean run = true;
	
	public void ranN(int num) {
			if(ans == num) {
				System.out.println(cnt+"번 만에 정답!!");
				run=false;
			}else if(ans>num) {
				System.out.println("UP");
			}else if(ans<num) {
				System.out.println("DOWN");
			}
			cnt++;
		}
		
}
