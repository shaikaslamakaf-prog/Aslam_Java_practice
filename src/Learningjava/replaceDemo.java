package Learningjava;

public class replaceDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="aslam arhan affu arshi";
		String s2="affu";
		String s1=s.replace('a', 'b');
		System.out.println(s1);
		String s3=s.replaceAll("aslam", "affu");
		System.out.println(s3);
		System.out.println(s);
		String[] words = s.split("\\s", 1);
		for(String w:words)
		{
		System.out.println(w);
		}

	}

}
