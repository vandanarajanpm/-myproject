package assignment3;

class OnSeason{
	void discount(double price) {
		double finalPrice=price - (price * 0.40);
		System.out.println(" On season final price:"+finalPrice);
	}
}

class Offseason{
	void discount(double price) {
		double finalPrice = price - (price*0.15);
		System.out.println("Off season final price:"+finalPrice);
	}
}

public class Discount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double price = 3000;
		
		OnSeason a = new OnSeason();
		a.discount(price);
		
		Offseason b = new Offseason();
		b.discount(price);
		

	}

}


