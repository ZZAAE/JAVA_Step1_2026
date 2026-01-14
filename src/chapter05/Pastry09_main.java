package chapter05;

public class Pastry09_main {

	public static void main(String[] args) {
		Pastry09 bread = new Pastry09();
		
		bread.makeBread();
		bread.makeBread(5);
		bread.makeBread(6, "크림");
		
		bread.order();
	}

}
