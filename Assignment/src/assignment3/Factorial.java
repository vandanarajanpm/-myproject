package assignment3;

public class Factorial {
	public static int Factorial(int n) {
        int fact = 1;
        for (int i = 1; i <= n; i++) {
            fact = fact * i;
        }
        return fact;
    }

    public static void main(String[] args) {
		
		// TODO Auto-generated method stub
		int number = 6;
        int result = Factorial(number);
        System.out.println("Factorial of " + number + " is: " + result);
    }
}