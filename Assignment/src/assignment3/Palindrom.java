package assignment3;

import java.util.Scanner;

public class Palindrom {

	
		// TODO Auto-generated method stub
		static boolean palindrom(int number) {
		int num = number;
		int a=number;
		int reverse=0;
		 
		while(num != 0) {
	      reverse=reverse*10+num %10;
		  num=num/10;
			 }
		 return a==reverse;
		 }
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			System.out.print("Enter a number:");
			int number = sc.nextInt();
			
			if(palindrom(number)) {
				System.out.println("palindrom");
			}
			else
			{
				System.out.println("not a palindrom");
			}
			
		}
		}
		
       


