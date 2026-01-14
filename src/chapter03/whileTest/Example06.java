package chapter03.whileTest;

import java.util.Scanner;

public class Example06 {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		boolean run = true;
		int choice, cnt, temperture, size, price, des;
		String[] menu= {"", ""};
		String desert="";
		int totalPrice = 0;
		
		while(run) {
			
			System.out.println("\n╔════════════════════════════════════════╗");
            System.out.println("║           스마트 카페 주문 시스템            ║");
            System.out.println("╚════════════════════════════════════════╝\n");
            System.out.println("1. 커피 주문 | 2. 디저트 주문 | 3. 영수증 출력 | 4. 종료 ");
            System.out.println("---------------------------------------------------------");
            System.out.println("선택 >> ");
			
			choice = scan.nextInt();
			if(choice==1) {
				price=4000;
				System.out.print("주문 수량 : ");
				cnt=scan.nextInt();
				System.out.print("온도 선택 (1. HOT / 2. ICE) : ");
				temperture=scan.nextInt();
				if(temperture==2) {
					price+=500;
					menu[0]="ICE";
				}else {
					menu[0]="HOT";
				}
				System.out.print("사이즈 (1. Regular / 2. Large) : ");
				size=scan.nextInt();
				if(size==2) {
					price+=500;
					menu[1]="Large";
				}else {
					menu[1]="Regular";
				}
				System.out.println("=== 커피 주문 내역 ===");
				for(int i=1;i<=cnt;i++) {
					System.out.println(i+". "+menu[0]+" 아메리카노 ("+menu[1]+") - "+price+"원");
				}
				totalPrice=price*cnt;
				System.out.println("총 금액 : "+totalPrice+"원");
			}else if(choice==2) {
				int dPrice=0;
				String emoji="";
				System.out.print("주문 수량 : ");
				cnt=scan.nextInt();
				System.out.print("주문할 디저트(1. 케이크 2. 쿠키 3. 마카롱) : ");
				desert=scan.next();
				if(desert.equals("케이크")) {
					dPrice=5000;
					emoji="🍰";
				}else if(desert.equals("쿠키")) {
					dPrice=1500;
					emoji="🍪";
				}else if(desert.equals("마카롱")) {
					dPrice=3000;
					emoji="🧁";
				}
				
				System.out.println("=== 디저트 주문 내역 ===");
				for(int i=1;i<=cnt;i++) {
					System.out.println(i+". "+emoji+" "+desert+" "+" - "+dPrice+"원");
				}
				if(cnt>=3) {
					int dis = (int)(dPrice * 0.1);
					System.out.println("3개 이상 구매 할인! - "+dis+"원");
					dPrice-=dis;
				}
				System.out.println("총 금액 : "+dPrice);
				
			}else if(choice==3) {
				System.out.println("\n╔═══════════════════════════════════════╗");
                System.out.println("║             📜 영 수 증 📜              ║");
                System.out.println("╠═══════════════════════════════════════╣");
                System.out.println("║          스마트 카페에서 구매해주셔서        ║");
                System.out.println("║               감사합니다!                ║");
                System.out.println("╚═══════════════════════════════════════╝\n");
			}else if(choice==4) {
				System.out.println("방문해주셔서 감사합니다!");
			}
		}

	}

}
