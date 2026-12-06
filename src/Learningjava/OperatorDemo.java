package Learningjava;

public class OperatorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x=5;
		int y=10;
		int a=(++x);
		int b=y++; //C.E
		int c=a+b;
		System.out.println(a);
		System.out.println(b);
		System.out.println(y);
		System.out.println(c);
		System.out.println(c+2);
		System.out.println(10>20?11:22); //false
		System.out.println(10>2?11:22); //true
		//&,| and &&,|| bth are same, the nly diff is &&,|| chcks the secnd cnditin based n first cnditin
		
		int g=0; 
		switch(g) 
		{ 
		case 0: 
		    System.out.println("hello"); 
		     //break ; 
		case 1: 
		    System.out.println("hi"); 
		  //  break;
		case 2:
			System.out.println("slam");
		} 

	}

}
