package Learningjava;

import java.util.Arrays;

public class split_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "iamshaiksalam";
	    String[] ar=s.split("s");
	    //converting array string to string
		System.out.println(Arrays.toString(ar));
		System.out.println(s);
		System.out.println(s.startsWith("i"));
		System.out.println(s.endsWith("m"));
		System.out.println(s.charAt(3));
		

	}

}
