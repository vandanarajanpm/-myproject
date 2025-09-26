package assignment3;

public class Voting {
	public static boolean eligible(int age){
	
	return age >= 18;

	}

	public static void main(String[] args) {
		int age =17;
		// TODO Auto-generated method stub
		if (eligible(age)) {
            System.out.println("Eligible to vote");
        } else {
            System.out.println("Not eligible to vote");
	}

	}
}
