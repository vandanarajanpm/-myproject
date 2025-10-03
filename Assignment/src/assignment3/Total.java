package assignment3;

public class Total {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FullTimeEmployee fullTimeEmp = new FullTimeEmployee("Anu", 60);
        System.out.println(fullTimeEmp.name  + " salary: " + fullTimeEmp.calculateSalary());
        
        ContractEmployee contractEmployee = new ContractEmployee("Ann",50,20);
        System.out.println(contractEmployee.name  + "salary:" +contractEmployee.calculateSalary());
		}}


