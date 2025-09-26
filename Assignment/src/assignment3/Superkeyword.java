package assignment3;


class Addition{
	int add(int a,int b) {
		return a+b;
	}
}
 class Divisible extends Addition{
	 void divisibleorNot(int a,int b) {
		 int sum=super.add(a, b);
		 if(sum % 10 ==0) {
			 System.out.println("Divisible by 10");
			 
		 }
		 else
		 {
			 System.out.println("Not divisible by 10");
		 }
	 }
 }



public class Superkeyword {

	public static void main(String[] args) {
		
		// TODO Auto-generated method stub
    Divisible s = new Divisible();
    s.divisibleorNot(10, 20);
	

}

}

