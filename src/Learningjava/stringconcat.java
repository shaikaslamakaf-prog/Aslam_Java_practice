package Learningjava;

public class stringconcat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String s= "aslam" + "shaik";
		System.out.println(s);
		String s1="arru";
		String s2="shaik";
		String s4= new String("arshi");
		String s5= new String("shaik");
		System.out.println(s1.concat(s2));
		String s3= String.format(s4, s5);
		String s6= String.join(s4, s5);
		System.out.println(s3.toString());
		System.out.println(s6.toString());
		

	}

}
