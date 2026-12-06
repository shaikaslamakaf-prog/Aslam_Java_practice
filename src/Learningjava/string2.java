package Learningjava;

public class string2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s=" iam aslam shaik";
		String s1="imaslam";
		String s2= new String("imaslam");
		String[] arr=s.split("s", 2);
		System.out.println(arr.length);
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(s.intern());
		System.out.println(s.indexOf('s'));
		//System.out.println(s.indexOf(s.hashCode()));
		// convert to upper case
		System.out.println(s.toUpperCase());
		System.out.println(s.trim());
		// comparing with equal()
		System.out.println(s.equalsIgnoreCase(s1));
		//comparing by == operator
		System.out.println(s==s1);
		//compare by compateTo()
		System.out.println(s.compareTo(" iam a"));
		System.out.println(s1.equalsIgnoreCase(s2));
		System.out.println(s1==s2);
		String s3= s.trim().replace("iam", "");
		System.out.println(s3);
		

	}

}
