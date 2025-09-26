package assignment3;

public class NameAge {
	static String name;
	static int age;
	
	public static void m1() {
        name = "vandana";
        age = 27;
	}
	public static void m2() { 
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
	}
	public static void main(String[] args) {
		m1(); 
        m2(); // TODO Auto-generated method stub

	}

}
