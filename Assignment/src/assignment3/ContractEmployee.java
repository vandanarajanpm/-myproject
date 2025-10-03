package assignment3;

public  class ContractEmployee extends Employee {
	
	int workingHours;
	ContractEmployee(String name,double paymentHour,int workingHourse){
		super(name,paymentHour);
		this.workingHours=workingHourse;
	}
	
	double calculateSalary() {
		return paymentPerHour * workingHours;
	}}




