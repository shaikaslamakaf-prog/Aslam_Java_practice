package interview_practise;

public class RevString {

	public static void main(String[] args) {
		
		String s="aslam";
		String p= s.concat("shaik");
		System.out.println("name: " +s);
		System.out.println("name: " +p);
		System.out.println(p.substring(0,6));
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
