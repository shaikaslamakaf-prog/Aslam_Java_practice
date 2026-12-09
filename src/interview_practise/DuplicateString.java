package interview_practise;

public class DuplicateString {

	public static void main(String[] args) {
		
		String s="aslsa";
		String rev="";
        char[] ch=s.toCharArray();
        for(char c:ch) {
        	rev=c+rev;
        }
        System.out.println("string rev: " +rev);
        if(rev.equals(s))
        	System.out.println("it is polindrome");
        	else
        		System.out.println("it is not polindrome");
        
        }

}
