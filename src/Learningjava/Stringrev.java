package Learningjava;

import java.util.Scanner;

public class Stringrev {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//String s = "mada";
		// we can read input from console for this Scanner class
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter Your String");
		String s= sc.next();
		String rev="";
		int len= s.length();
		for(int i=len-1; i>=0;i--)
		{
			//System.out.println(s.charAt(i));
			rev=rev+ s.charAt(i);
			
		}
		System.out.println("reverse string is: "+ rev);
		if(s.equalsIgnoreCase(rev))
		{
			System.out.println("given text is polyndrome");
		}
		else
		{
			System.out.println("given text is NOT polyndrome");
		}

	}

}
