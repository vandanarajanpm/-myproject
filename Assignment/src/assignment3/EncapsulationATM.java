package assignment3;
import java.util.Scanner;

class Bank{
	
private int pin;
public void setPin(int pin) {
	this.pin=pin;
	
}
public void withdraw() {
	if(pin == 1001 || pin == 1234 || pin == 1212) {
		System.out.println("Valid pin.Transaction success");
		
	}
	else 
	{
		System.out.println("Invaild pin. failed");
		
	}
	
}
}
public class EncapsulationATM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		Bank a = new Bank();
		System.out.print("Enter your ATMpin:");
		int enteredpin = sc.nextInt();
		a.setPin(enteredpin);
		a.withdraw();
		

	}

}
