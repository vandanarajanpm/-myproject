package assignment3;

public class HDFC implements RBI {
	
	public void recurringDeposit(double amount,int duration) {
		
		double maturityAmount = (amount * duration)+(amount * duration * (duration + 1) * rate)/(2*12*100);
		
		System.out.println("Mothly deposit:" + amount);
		System.out.println("Duration (month):"+duration);
		System.out.println("Interest Rate:" + rate);
		System.out.println("Maturity amount:" +maturityAmount);
	}}

