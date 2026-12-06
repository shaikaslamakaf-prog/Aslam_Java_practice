package Learningjava;

public class oddPosition {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s="Welcometoaslamworld";
		String str=s.trim();
		char[] ch = str.toCharArray();
	//	int count=0;
		System.out.println("odd chars are: ");
		for(int i=0; i<ch.length-1;i++)
		{
			if(i%2!=0)
			System.out.println("odd position: "   + ch[i]);
			
			// to count specific char
//			if(ch[i]=='l')
//				count ++;
				
		}
		//System.out.println(count);

	}

}
