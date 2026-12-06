package Learningjava;

public class stringcompare {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1="Sachin";  
		   String s2="SACHIN";  
		   String s4="Sachin";  
		   String s3=new String("Sachin"); 		  
		   System.out.println(s1.equals(s2));//false  
		   System.out.println(s1.equalsIgnoreCase(s2));//true  
		   System.out.println(s1==s4);
		   System.out.println(s1==s3); //false(because s3 refers to instance created in nonpool)  

	}

}
