package chapter06;

public class Product {
	String name;
	int price;
	float discountRate;
	
	public Product() {
		
	}
	
	public Product(String name, int price) {
		super();
		this.name = name;
		this.price = price;
	}

	public Product(String name, int price, float discountRate) {
		super();
		this.name = name;
		this.price = price;
		this.discountRate = discountRate;
	}
	
	public int getDiscountPrice() {
		return (int)(price - (price * discountRate));
	}
	
	public void showInfo() {
		System.out.println("상품명: " + name + " | 원가: " + price + " | 할인률: " + discountRate +" | 할인된 가격: "+getDiscountPrice()+"원");
	}
	
	
}
