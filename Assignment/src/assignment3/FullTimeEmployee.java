package assignment3;

public  class FullTimeEmployee  extends Employee{
	FullTimeEmployee(String name,double paymentPerHour){
		super(name,paymentPerHour);
	}
	double calculateSalary() {
		return paymentPerHour * 8;
	}}
