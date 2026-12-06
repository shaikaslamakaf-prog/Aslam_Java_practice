package Learningjava;

public class LoopsDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i=2, j=5;
//		do 
//			System.out.println("entering first time");
//		//	System.out.println("entering secnd time");
//		
		while(i>j)
		System.out.println("while loop exe");		
		i++;
		System.out.println(i);
		int x=2;
		for(i=0;i<10;i++) {
			if(i%x==0)
				continue;
				System.out.println(i);
		
		}

	}

}
