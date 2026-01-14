package chapter06;

public class StudentInfoMain {

	public static void main(String[] args) {
		StudentInfo06 studentchoi = new StudentInfo06(1004,"최백설", 3, "일산동구");

		//출력
		System.out.println(studentchoi.studentID);
		System.out.println(studentchoi.getStudentName());
		System.out.println(studentchoi.grade);
		System.out.println(studentchoi.address);
		
		System.out.println();
		
		//기본생성자
		StudentInfo06 studentKim = new StudentInfo06();
		studentKim.setStudentName("최백설");
		studentKim.address = "일산동구";
		System.out.println(studentKim.getStudentName());
		System.out.println(studentKim.address);
		
		
	}
	
	
	

}
