package Learningjava;

public class Stringdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s ="im using javastring";
		System.out.println(s.charAt(2));
		// to find index of letter
		System.out.println(s.indexOf("m"));
		// to print from here to there in string
		System.out.println(s.substring(2, 7));
		//to print if we dont give end index
		System.out.println(s.substring(3));
		//to concatinate
		System.out.println(s.concat(" by aslam"));
		System.out.println(s);
		// to remove white space
		System.out.println(s.trim().toUpperCase());
		//to change to upper case
		System.out.println(s.toUpperCase());
		//to split the string
		//s.split(" ");
		// now string is split into 3 strings and it should be saved as array
		String arr[] = s.split(" ");
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		System.out.println(s.length());
		// replacing a char
		System.out.println(s.replace("j", "m"));
	}

}
