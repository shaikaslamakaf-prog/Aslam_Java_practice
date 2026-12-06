package Learningjava;

public class strbufferdemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StringBuffer sb = new StringBuffer("Hello");
		StringBuffer sb0 = new StringBuffer();
		StringBuffer sb1= new StringBuffer("hiaslam");
		StringBuffer sb2= new StringBuffer("hi im aslam and i love coading");
		// for concat
		sb.append("Aslam");
		System.out.println(sb);
		// for insert
		System.out.println(sb1.insert(2, "shaik"));
		// for replace
		sb1.replace(7, 12, "arru");
		System.out.println(sb1);
		//to delete
		sb1.delete(2, 7);
		System.out.println(sb1);
		System.out.println(sb1.append("aslu"));
		System.out.println(sb1.reverse());
		System.out.println(sb0.capacity());
		System.out.println(sb1.capacity());
		System.out.println(sb2.length());
		System.out.println(sb2.capacity());
	}

}
