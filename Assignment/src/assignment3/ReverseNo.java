package assignment3;
public class ReverseNo {
	// TODO Auto-generated method stub
    int number;

ReverseNo(int number){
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

ReverseNo(String message,int number){
	  System.out.println(message);
	  new ReverseNo(number);
	  
}

public static void main(String[] args) {
	  new ReverseNo("Finding reverse......",1234);
}
}



