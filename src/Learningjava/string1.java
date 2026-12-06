package Learningjava;

public class string1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
				
		String s="imshaikaslam";
		System.out.println(s);
		System.out.println(s.length());
		System.out.println(s.charAt(4));
		//System.out.println(s.format(s, "aslu"));
		// substring with begining
		System.out.println(s.substring(2));
		// substring with begining and end
		System.out.println(s.substring(7, 9));
		//string contains
		System.out.println(s.contains("a"));
		System.out.println(s.equals("imshaikaslam"));
		System.out.println(s.concat("aslu"));
		System.out.println(s.replace('s', 'u'));
		String[] arr= s.split("a");
		System.out.println(arr.length);
		System.out.println(arr[0]);
		System.out.println(arr[1]);
		System.out.println(arr[2]);
		
		

	}

}
