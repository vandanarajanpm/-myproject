package assignment3;

import java.util.Scanner;




public class InheritanceEmployee {

	double basicPay;
	double deduction;
	double bonus;
    
	void getInput() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter basic pay:");
		basicPay = sc.nextDouble();
		
		System.out.println("Enter Deduction:");
		deduction = sc.nextDouble();
		
		System.out.println("Enter bonus:");
		bonus = sc.nextDouble();
	}
	}
    class SalaryDetails extends InheritanceEmployee{
    	double hra,pf;
    	
    	void calculateHraPf() {
    		hra = 0.05 * basicPay;
    	
    		pf=0.20 * basicPay;
    	}
    }
    class SalarySlip extends SalaryDetails{
    	double total;
    	
    void calculateTotal() {
    	total = basicPay + hra - pf - deduction + bonus;
    }
    void showShip() {
    	System.out.println("Basic pay :"+basicPay);
    	System.out.println("Deduction :"+deduction);
    	System.out.println("HRA (5%)  :"+hra);
    	System.out.println("PF (20%)  :"+pf);
    	System.out.println("Bonus     :"+bonus);
    	System.out.println("Net salary  :"+total);
    	
    	
    }
    	
    	

	}



