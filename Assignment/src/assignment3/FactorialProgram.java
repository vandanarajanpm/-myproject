package assignment3;

public class FactorialProgram {

	
		// TODO Auto-generated method stub
		//method to calculate factorial
		public static int factorial(int number) {
			int factorial=1;
			for(int i=1;i<=number;i++) {
				 factorial=factorial * i;
				
			}
			return factorial;
		}
		//method to print the result
		public static void print(int number) {
			int result=factorial(number);
			//call calculation method
			System.out.println("factorial of "+number+" is:"+result);
			
		
			

	}
		public static void main(String[] args) {
			//call print method
			print(5);
		}
}      
