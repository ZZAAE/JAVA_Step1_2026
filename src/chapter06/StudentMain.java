package chapter06;

public class StudentMain {

	public static void main(String[] args) {

		//기본 생성자를 이용한 student1 객체 생성
		Student07 student1 = new Student07();
		//이름 주소를 입력하고 출력(showStudentInfo)
		student1.studentName="장나나";
		student1.address="강원도";
		student1.grade=3;
		student1.showStudentInfo();
		
		System.out.println();
		//생성자를 이용한 초기화 student2
		Student07 student2 = new Student07("고길동", "경기도");
		//이름 주소를 입력하고 출력(showStudentInfo)
		student2.showStudentInfo();
		
		System.out.println();
		
		//getter/setter를 이용한 초기화 3
		Student07 student3 = new Student07();
		
		student3.setStudentName("홍길동");
		student3.setAddress("서울시");
		student3.setGrade(3);
		//이름 주소를 입력하고 출력(showStudentInfo)
		student3.showStudentInfo();
		//get~
		System.out.print(student3.getStudentName()+", ");
		System.out.println(student3.getAddress());
		
	}

}
