package assignment3;

public class FactorialProgram {

	public static int factorial(int number) {
	int factorial=1;
	for(int i=1;i<=number;i++) {
	factorial=factorial * i;
				
	}
	return factorial;
	}
		
	public static void print(int number) {
	int result=factorial(number);
			
	System.out.println("factorial of "+number+" is:"+result);
			
		}
		public static void main(String[] args) {
			
			print(5);
		}
}      
