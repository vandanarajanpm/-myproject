package assignment3;


class Address{
	String city;
	String state;
	String country;
	public Address(String city,String state,String country) {
		this.city=city;
		this.state=state;
		this.country=country;
	}
}
class Student{
	int rollno;
	String name;
	Address address;
	public Student(int rollno,String name,Address address) {
		this.rollno=rollno;
		this.name=name;
		this.address=address;
		
	}
	public void display() {
		System.out.println("Student id:"+rollno+ "\tStudent name:"+name);
		System.out.println("Student address:"+address.city+"\t"+address.state+"\t"+address.country);
	}
}


public class StudentAggrigation {
	public static void main(String[] args) {
		Address address=new Address("Kovoor","Calicut","Kerala");
		Student student=new Student(01,"vandana",address);
		System.out.println("Details of the student:");
		student.display();
		
	}
}
	


