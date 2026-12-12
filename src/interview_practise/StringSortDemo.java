package interview_practise;

import java.util.Arrays;

public class StringSortDemo {

	public static void main(String[] args) {
		String s="shaik";
		char[] ch= s.toCharArray();
		Arrays.sort(ch);
		String sorted= new String(ch);
		System.out.println(sorted);
		System.out.println(s);
		System.out.println(sorted);
		
	}

}
