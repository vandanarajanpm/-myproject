package assignment3;



public class ReverseNo {
	// TODO Auto-generated method stub
    int number;//instance variable

ReverseNo(int number){//Constructor 1 reverse logic
	  this.number = number;
	  int reverse=0;
	  int temp=number;
	  
	  while (temp!=0) {
		  int digit = temp % 10;
		  reverse=reverse *10 + digit;
		  temp=temp/10;
	  }
	  System.out.println("Reverse of "+number + " is:"+reverse);
	  
}
//constructor 2- prints message and calls first constructor
ReverseNo(String message,int number){
	  System.out.println(message);
	  new ReverseNo(number);
	  
}
//main method -only one constructor is called from main() the one that takes the message and number
//internally,it calls the second constructor to calculate and print reverse
public static void main(String[] args) {
	  new ReverseNo("Finding reverse......",1234);
}
}



