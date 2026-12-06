package Learningjava;

public class reversestring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aslam";
		String rev="";
		char[] ch=s.toCharArray();
		System.out.println("original string is: " +s);
//		for(int i=s.length()-1;i>=0;i--) 
//		{
//			System.out.println(ch[i]);
//			rev=rev+ch[i];
//			//rev=ch[i]+rev; ives same string
//		}
		for(char c : ch) {
			System.out.println(c);
			rev=c+rev;
		}
		String rev1=rev.toUpperCase();
		System.out.println("reverse string is: " +rev);
		System.out.println("Reverse sting in upper case: " +rev1);
		if(s.equalsIgnoreCase(rev1))
		{
			System.out.println("its polindrome");
		}
		else
			System.out.println("not polindrome");

	}

}
