package chapter06;

public class TakeTrans08 {

	public static void main(String[] args) {
		
		//학생 2명 생성(studentJames, studentTom)
		StdInfo studentJames = new StdInfo("James", 20000);
		StdInfo studentTom = new StdInfo("Tom", 20000);
		
		//studentJames가 bus100번 버스 타기
		Bus bus100 = new Bus(100);
		studentJames.takeBus(bus100);
		studentJames.showinfo();
		bus100.showinfo();
		
		System.out.println("--------------------------------------------");
		
		//studentTom이 bus999번 버스 타기
		Bus bus999 = new Bus(999);
		studentTom.takeBus(bus999);
		studentTom.showinfo();
		bus999.showinfo();
		
		System.out.println("--------------------------------------------");
		
		Subway sub2 = new Subway("2호선");
		studentJames.takeSubway(sub2);
		studentJames.showinfo();
		sub2.showinfo();
		
		System.out.println("--------------------------------------------");
		
		Subway sub3 = new Subway("3호선");
		studentTom.takeSubway(sub3);
		studentTom.showinfo();
		sub3.showinfo();
	}

}
