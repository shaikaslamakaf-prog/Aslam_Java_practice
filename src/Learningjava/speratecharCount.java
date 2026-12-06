package Learningjava;

public class speratecharCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "abcd1234@%%!gsgsg     ^#^#999";
		int alph=0;
		int num=0;
		int spl=0;
		//char[] ch =s.toCharArray();
				
		for(int i=0;i<s.length();i++)
		{
			//int asci= s.codePointAt(i);
			char ch= s.charAt(i);
			if(ch >='a'&& ch<='z'|| ch>='A'&& ch<='Z')
				
				alph++;
			else if(ch >='0' && ch <='9')
				num++;
			else
				spl++;
			//System.out.println(asci);
				
		}
		System.out.println("total alphabets are: " +alph);
		System.out.println("total numbers are: " +num);
		System.out.println("total specials are: " +spl);
		//System.out.println();

	}

}
