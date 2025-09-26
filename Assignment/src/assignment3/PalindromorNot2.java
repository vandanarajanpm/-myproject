package assignment3;

public class PalindromorNot2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] words= {"java","malayalam"};
		for(int i=0;i<words.length;i++) {
			String word =words[i];
			String reversed="";
		for(int j=word.length()-1;j>=0;j--){
			char ch=word.charAt(j);
			reversed=reversed+ch;
			
		}
		if(word.equals(reversed)) {
			System.out.println(word + " is a palindrome");
			
		}
		else
		{
			System.out.println(word+ " is not a palindrome");
		}
			
			
		}
		

	}
	}


