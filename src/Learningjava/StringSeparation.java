package Learningjava;

public class StringSeparation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String str = "geeks01$$for02geeks03!@!!";
		int alph=0;
		int num=0;
		int spcl=0;
		for(int i=0;i<str.length();i++)
		{
			char ch = str.charAt(i);
			if(ch >= 'a' && ch <= 'z' || ch >='A' && ch <= 'Z')
			{
				alph++;
			}
			else if(ch>='0' && ch <= '9')
			{
				num++;
			}
			else
				spcl++;
		}
		System.out.println("string count is: "+str.length());
		System.out.println("aplhabets count is: "+alph);
		System.out.println("Numeric count is: "+num);
		System.out.println("Special char count is: "+spcl);
		
	}

}
